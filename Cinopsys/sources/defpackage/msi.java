package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public enum msi {
    /* JADX INFO: Fake field, exist only in values array */
    PLUS('+', "", ",", false, true),
    /* JADX INFO: Fake field, exist only in values array */
    HASH('#', "#", ",", false, true),
    /* JADX INFO: Fake field, exist only in values array */
    DOT('.', ".", ".", false, false),
    /* JADX INFO: Fake field, exist only in values array */
    FORWARD_SLASH('/', "/", "/", false, false),
    /* JADX INFO: Fake field, exist only in values array */
    SEMI_COLON(';', ";", ";", true, false),
    /* JADX INFO: Fake field, exist only in values array */
    QUERY('?', "?", "&", true, false),
    /* JADX INFO: Fake field, exist only in values array */
    AMP('&', "&", "&", true, false),
    SIMPLE(null, "", ",", false, false);

    public final Character q;
    public final String t;
    public final String u;
    public final boolean v;
    public final boolean w;

    msi(Character ch, String str, String str2, boolean z, boolean z2) {
        this.q = ch;
        this.t = str;
        this.u = str2;
        this.v = z;
        this.w = z2;
        if (ch != null) {
            nsi.a.put(ch, this);
        }
    }

    public final String a(String str) {
        return this.w ? w42.d.c(str) : w42.b.c(str);
    }
}
