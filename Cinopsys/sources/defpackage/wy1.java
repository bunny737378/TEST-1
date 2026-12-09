package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wy1 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ double t;

    public /* synthetic */ wy1(double d, byte b) {
        this.q = b;
        this.t = d;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        double dDoubleValue = ((Double) obj).doubleValue() + this.t;
        switch (b) {
            case 0:
                break;
        }
        return Double.valueOf(dDoubleValue);
    }
}
