package com.zkcarl.zhitang;

/** Numeric Sibionics GS3 account id used by the V3 handshake. */
public final class GetGS3ID {
    private GetGS3ID() {}

    public static String current() {
        long id = Natives.getGS3id();
        return id == 0L ? "" : Long.toString(id);
    }

    /** Empty text keeps the saved id. A positive integer replaces it. */
    public static boolean save(String text) {
        if (text == null)
            return false;
        String trimmed = text.trim();
        if (trimmed.isEmpty())
            return true;
        try {
            long id = Long.parseLong(trimmed);
            if (id <= 0L)
                return false;
            Natives.saveGS3id(id);
            return true;
        } catch (NumberFormatException ignored) {
            return false;
        }
    }
}
