package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gf4 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gf4) && cf4.c(10.0f, 10.0f) && cf4.c(40.0f, 40.0f) && cf4.c(10.0f, 10.0f) && cf4.c(40.0f, 40.0f);
    }

    public final int hashCode() {
        return 905970895;
    }

    public final String toString() {
        String strD = cf4.d(10.0f);
        String strD2 = cf4.d(40.0f);
        return cg5.r(tb2.t("DpTouchBoundsExpansion(start=", strD, ", top=", strD2, ", end="), cf4.d(10.0f), ", bottom=", cf4.d(40.0f), ", isLayoutDirectionAware=true)");
    }
}
