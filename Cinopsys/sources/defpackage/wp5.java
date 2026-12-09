package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wp5 {
    public static final wp5 d = new wp5("", "", false);
    public static final wp5 e = new wp5("\n", "  ", true);
    public final String a;
    public final String b;
    public final boolean c;

    public wp5(String str, String str2, boolean z) {
        if (!str.matches("[\r\n]*")) {
            ds.i("Only combinations of \\n and \\r are allowed in newline.");
            throw null;
        }
        if (!str2.matches("[ \t]*")) {
            ds.i("Only combinations of spaces and tabs are allowed in indent.");
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = z;
    }
}
