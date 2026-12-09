package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r5i implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ f7i t;
    public final /* synthetic */ m1d u;

    public /* synthetic */ r5i(f7i f7iVar, m1d m1dVar, byte b) {
        this.q = b;
        this.t = f7iVar;
        this.u = m1dVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        m1d m1dVar = this.u;
        f7i f7iVar = this.t;
        String str = (String) obj;
        switch (b) {
            case 0:
                str.getClass();
                leg.X0(f7iVar.u.a, null, str + " - returning partial success (" + m1dVar.q + " items synced)", false);
                break;
            case 1:
                leg.X0(f7iVar.u.a, null, fk2.m(m1dVar.q, str, " - returning partial success (", " liked comments synced)"), false);
                break;
            case 2:
                leg.X0(f7iVar.u.a, null, fk2.m(m1dVar.q, str, " - returning partial success (", " episode ratings synced)"), false);
                break;
            case 3:
                leg.X0(f7iVar.u.a, null, fk2.m(m1dVar.q, str, " - returning partial success (", " hidden seasons synced)"), false);
                break;
            case 4:
                leg.X0(f7iVar.u.a, null, fk2.m(m1dVar.q, str, " - returning partial success (", " notes synced)"), false);
                break;
            default:
                leg.X0(f7iVar.u.a, null, fk2.m(m1dVar.q, str, " - returning partial success (", " season ratings synced)"), false);
                break;
        }
        return woiVar;
    }
}
