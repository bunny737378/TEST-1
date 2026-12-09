package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class x1d extends RuntimeException {
    public final short q;
    public final String t;
    public final ArrayList u;
    public final String v;

    public x1d(String str, String str2, ArrayList arrayList) {
        super("429 ".concat(str));
        this.q = (short) 429;
        this.t = str;
        this.u = arrayList;
        this.v = str2;
    }
}
