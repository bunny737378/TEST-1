package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bn6 extends ojg implements ut5 {
    public final /* synthetic */ byte w = 1;
    public boolean x;
    public /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn6(boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((bn6) v((ja3) obj2, (ip6) obj)).x(woiVar);
                return woiVar;
            default:
                return ((bn6) v((ja3) obj2, (String) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                bn6 bn6Var = new bn6(this.x, ja3Var);
                bn6Var.y = obj;
                return bn6Var;
            default:
                bn6 bn6Var2 = new bn6(2, ja3Var);
                bn6Var2.y = obj;
                return bn6Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                ip6 ip6Var = (ip6) this.y;
                d26.N(obj);
                j23 j23Var = ip6Var.f;
                al0 al0Var = gn6.c;
                final boolean z = this.x;
                j23Var.a(al0Var, new et5() { // from class: an6
                    @Override // defpackage.et5
                    public final Object b() {
                        return Boolean.valueOf(z);
                    }
                });
                return woi.a;
            default:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                String str = (String) this.y;
                y9e y9eVar = pjc.u;
                vkc vkcVar = bki.D().q;
                this.x = true;
                Object objJ = n7b.J(vkcVar, str, this);
                jc3 jc3Var = jc3.q;
                return objJ == jc3Var ? jc3Var : objJ;
        }
    }

    public /* synthetic */ bn6(int i, ja3 ja3Var) {
        super(i, ja3Var);
    }

    public bn6() {
        super(2, null);
    }
}
