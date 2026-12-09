package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class no0 extends zv2 {
    public final mq0 a;
    public final yv2 b;

    public no0(mq0 mq0Var, yv2 yv2Var) {
        this.a = mq0Var;
        this.b = yv2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zv2)) {
            return false;
        }
        zv2 zv2Var = (zv2) obj;
        mq0 mq0Var = this.a;
        if (mq0Var == null) {
            if (((no0) zv2Var).a != null) {
                return false;
            }
        } else if (!mq0Var.equals(((no0) zv2Var).a)) {
            return false;
        }
        yv2 yv2Var = this.b;
        no0 no0Var = (no0) zv2Var;
        if (yv2Var == null) {
            return no0Var.b == null;
        }
        return yv2Var.equals(no0Var.b);
    }

    public final int hashCode() {
        mq0 mq0Var = this.a;
        int iHashCode = ((mq0Var == null ? 0 : mq0Var.hashCode()) ^ 1000003) * 1000003;
        yv2 yv2Var = this.b;
        return iHashCode ^ (yv2Var != null ? yv2Var.hashCode() : 0);
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + this.b + "}";
    }
}
