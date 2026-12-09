package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class n87 extends IOException {
    public boolean q;

    public static n87 a() {
        return new n87("Protocol message contained an invalid tag (zero).");
    }

    public static n87 b() {
        return new n87("Protocol message had invalid UTF-8.");
    }

    public static k87 c() {
        return new k87("Protocol message tag had invalid wire type.");
    }

    public static n87 d() {
        return new n87("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static n87 e() {
        return new n87("Failed to parse the message.");
    }

    public static n87 f() {
        return new n87("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
