package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yz2 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ mge t;

    public /* synthetic */ yz2(mge mgeVar, byte b) {
        this.q = b;
        this.t = mgeVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        mge mgeVar = this.t;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (b) {
            case 0:
                mgeVar.b.j(new ode(zBooleanValue));
                break;
            case 1:
                mgeVar.b.j(new nee(zBooleanValue));
                break;
            default:
                if (!zBooleanValue) {
                    mgeVar.b.j(new ree(tl9.u));
                } else {
                    mgeVar.f.b();
                }
                break;
        }
        return woiVar;
    }
}
