package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class p87 extends IOException {
    public boolean q;

    public static p87 a() {
        return new p87("Protocol message had invalid UTF-8.");
    }

    public static m87 b() {
        return new m87("Protocol message tag had invalid wire type.");
    }

    public static p87 c() {
        return new p87("CodedInputStream encountered a malformed varint.");
    }

    public static p87 d() {
        return new p87("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static p87 e() {
        return new p87("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
