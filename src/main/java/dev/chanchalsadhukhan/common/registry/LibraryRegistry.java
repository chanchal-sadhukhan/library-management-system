package dev.chanchalsadhukhan.common.registry;

public final class LibraryRegistry {

    private static final LibraryRegistry INSTANCE =
            new LibraryRegistry();

    private String libraryName = "Central Library";

    private LibraryRegistry() {
    }

    public static LibraryRegistry getInstance() {
        return INSTANCE;
    }

    public String getLibraryName() {
        return libraryName;
    }

    public void setLibraryName(
            String libraryName
    ) {
        this.libraryName = libraryName;
    }
}
