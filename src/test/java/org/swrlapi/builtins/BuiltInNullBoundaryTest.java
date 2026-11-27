package org.swrlapi.builtins;

import org.junit.Test;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgument;
import org.swrlapi.exceptions.SWRLBuiltInException;
import org.swrlapi.exceptions.SWRLBuiltInLibraryException;

import java.io.File;
import java.lang.reflect.Proxy;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.*;

public class BuiltInNullBoundaryTest
{
  private final SWRLBuiltInBridge bridge = (SWRLBuiltInBridge)Proxy.newProxyInstance(
    SWRLBuiltInBridge.class.getClassLoader(), new Class<?>[]{SWRLBuiltInBridge.class},
    (proxy, method, arguments) -> { throw new AssertionError("Unexpected bridge call: " + method); });

  public static class Library extends AbstractSWRLBuiltInLibrary
  {
    boolean failReset;
    public Library() { super("test", "urn:test#", Collections.singleton("success")); }
    public boolean success(List<SWRLBuiltInArgument> arguments) throws SWRLBuiltInException {
      assertNotNull(getBuiltInBridge());
      checkThatInAntecedent();
      return true;
    }
    public boolean failure(List<SWRLBuiltInArgument> arguments) { throw new IllegalStateException(); }
    public Boolean missing(List<SWRLBuiltInArgument> arguments) { return null; }
    public boolean negative(List<SWRLBuiltInArgument> arguments) { return false; }
    @Override public void reset() throws SWRLBuiltInLibraryException {
      assertNotNull(getBuiltInBridge());
      if (failReset) throw new SWRLBuiltInLibraryException("reset failed");
    }
  }

  private boolean invoke(Library library, String name) throws Exception {
    return library.invokeBuiltInMethod(Library.class.getMethod(name, List.class), bridge,
      "rule", "test", name, 0, false, Collections.emptyList());
  }

  private void assertContextCleared(Library library) {
    assertThrows(SWRLBuiltInLibraryException.class, library::getBuiltInBridge);
    assertThrows(SWRLBuiltInLibraryException.class, library::checkThatInAntecedent);
  }

  @Test public void ordinaryBooleanResultsPreserveMeaning() throws Exception {
    Library library = new Library();
    assertTrue(invoke(library, "success"));
    assertContextCleared(library);
    assertFalse(invoke(library, "negative"));
    assertContextCleared(library);
  }

  @Test public void nullableReflectionResultHasCheckedFailure() throws Exception {
    Library library = new Library();
    SWRLBuiltInException error = assertThrows(SWRLBuiltInException.class, () -> invoke(library, "missing"));
    assertTrue(error.getMessage().contains("returned null instead of a boolean"));
    assertContextCleared(library);
    assertTrue(invoke(library, "success"));
  }

  @Test public void messageLessFailureClearsContextAndAllowsNextInvocation() throws Exception {
    Library library = new Library();
    SWRLBuiltInException error = assertThrows(SWRLBuiltInException.class, () -> invoke(library, "failure"));
    assertTrue(error.getCause() instanceof IllegalStateException);
    assertContextCleared(library);
    assertTrue(invoke(library, "success"));
  }

  @Test public void failedResetClearsContext() throws Exception {
    Library library = new Library();
    library.failReset = true;
    assertThrows(SWRLBuiltInLibraryException.class, () -> library.invokeResetMethod(bridge));
    assertContextCleared(library);
    library.failReset = false;
    library.invokeResetMethod(bridge);
    assertContextCleared(library);
    assertTrue(invoke(library, "success"));
  }

  @Test public void unreadableDirectoryFailsExplicitly() {
    File unreadable = new File("unreadable-builtins") {
      @Override public boolean exists() { return true; }
      @Override public boolean isDirectory() { return true; }
      @Override public File[] listFiles() { return null; }
    };
    SWRLBuiltInLibraryManager manager = new SWRLBuiltInLibraryManager();
    IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
      () -> manager.loadExternalSWRLBuiltInLibraries(unreadable));
    assertTrue(error.getMessage().contains("Cannot list built-in library directory"));
    assertTrue(manager.isSWRLBuiltIn("swrlb:add"));
  }
}
