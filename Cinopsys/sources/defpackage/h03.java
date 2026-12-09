package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h03 extends ybd implements ut5 {
    public int u;
    public int v;
    public int w;
    public boolean x;
    public /* synthetic */ ja3 y;
    public final /* synthetic */ i03 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h03(i03 i03Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = i03Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((h03) v((ja3) obj2, (c9e) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        h03 h03Var = new h03(this.z, ja3Var);
        h03Var.y = (ja3) obj;
        return h03Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int i;
        int i2;
        int i3;
        String strI;
        int i4;
        int i5;
        String str;
        i03 i03Var = this.z;
        p3a p3aVar = i03Var.q;
        z2a z2aVar = i03Var.u;
        c9e c9eVar = (c9e) this.y;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.w;
            i2 = this.v;
            i3 = this.u;
            d26.N(obj);
        }
        if (i3 >= Math.min(i03Var.v + 10, z2aVar.b)) {
            return woi.a;
        }
        int i6 = i3 + 1;
        int iC = z2aVar.c(i3);
        switch (iC) {
            case 0:
                strI = "up";
                break;
            case 1:
                String strO = bjb.o("down ", p3aVar.h(i2));
                i2++;
                strI = strO;
                break;
            case 2:
                strI = bjb.i(z2aVar.c(i6), z2aVar.c(i3 + 2), "remove ", " ");
                i6 = i3 + 3;
                break;
            case 3:
                int iC2 = z2aVar.c(i6);
                int iC3 = z2aVar.c(i3 + 2);
                int iC4 = z2aVar.c(i3 + 3);
                StringBuilder sbS = cg5.s(iC2, iC3, "move ", " ", " ");
                sbS.append(iC4);
                strI = sbS.toString();
                i6 = i3 + 4;
                break;
            case 4:
                strI = "clear";
                break;
            case 5:
                i4 = i3 + 2;
                int iC5 = z2aVar.c(i6);
                i5 = i2 + 1;
                str = "insertBottomUp " + iC5 + " " + p3aVar.h(i2);
                int i7 = i4;
                strI = str;
                i6 = i7;
                i2 = i5;
                break;
            case 6:
                i4 = i3 + 2;
                int iC6 = z2aVar.c(i6);
                i5 = i2 + 1;
                str = "insertTopDown " + iC6 + " " + p3aVar.h(i2);
                int i8 = i4;
                strI = str;
                i6 = i8;
                i2 = i5;
                break;
            case 7:
                Object objH = p3aVar.h(i2);
                objH.getClass();
                bki.h(2, objH);
                i2 += 2;
                strI = "apply " + ((ut5) objH);
                break;
            case 8:
                strI = bjb.o("reuse ", i03Var.t.h(i));
                i++;
                break;
            case 9:
                strI = "recompose pending";
                break;
            default:
                strI = bjb.C(iC, "unknown op: ");
                break;
        }
        this.y = c9eVar;
        this.u = i6;
        this.v = i2;
        this.w = i;
        this.x = true;
        c9eVar.d(this, i3 + ": " + strI);
        return jc3.q;
    }
}
