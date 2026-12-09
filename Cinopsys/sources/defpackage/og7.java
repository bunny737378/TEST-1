package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class og7 {
    public static final og7 a;

    static {
        og7 og7Var = new og7();
        if (cf4.b(0.0f, 0.0f) < 0 || cf4.b(0.0f, 0.0f) < 0 || cf4.b(0.0f, 0.0f) < 0 || cf4.b(0.0f, 0.0f) < 0) {
            i17.a("Layer outsets must be non-negative");
        }
        a = og7Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof og7) && cf4.c(0.0f, 0.0f) && cf4.c(0.0f, 0.0f) && cf4.c(0.0f, 0.0f) && cf4.c(0.0f, 0.0f);
        }
        return true;
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        String strD = cf4.d(0.0f);
        String strD2 = cf4.d(0.0f);
        return cg5.r(tb2.t("LayerOutsets(left=", strD, ", top=", strD2, ", right="), cf4.d(0.0f), ", bottom=", cf4.d(0.0f), ")");
    }
}
