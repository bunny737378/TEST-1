package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mq0 extends r25 {
    public final lq0 a;

    public mq0(lq0 lq0Var) {
        this.a = lq0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r25)) {
            return false;
        }
        lq0 lq0Var = this.a;
        mq0 mq0Var = (mq0) ((r25) obj);
        if (lq0Var == null) {
            return mq0Var.a == null;
        }
        return lq0Var.equals(mq0Var.a);
    }

    public final int hashCode() {
        lq0 lq0Var = this.a;
        return 1000003 ^ (lq0Var == null ? 0 : lq0Var.hashCode());
    }

    public final String toString() {
        return "ExternalPrivacyContext{prequest=" + this.a + "}";
    }
}
