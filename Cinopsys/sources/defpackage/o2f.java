package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class o2f {
    public final yxi a() {
        if (equals(m2f.a)) {
            return yxi.NOT_REQUESTED;
        }
        if (equals(n2f.a)) {
            return yxi.VERIFIED;
        }
        if (this instanceof k2f) {
            return yxi.FAILED;
        }
        qp3.c();
        return null;
    }
}
