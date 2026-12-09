package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pci extends ojg implements vt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ int y;
    public /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pci(Object obj, ja3 ja3Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = obj;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj4 = this.A;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                pci pciVar = new pci((sci) obj4, ja3Var, (byte) 0);
                pciVar.y = iIntValue;
                pciVar.z = iIntValue2;
                return pciVar.x(woiVar);
            case 1:
                pci pciVar2 = new pci((sci) obj4, ja3Var, (byte) 1);
                pciVar2.y = iIntValue;
                pciVar2.z = iIntValue2;
                return pciVar2.x(woiVar);
            default:
                pci pciVar3 = new pci((u68) obj4, ja3Var, (byte) 2);
                pciVar3.y = iIntValue;
                pciVar3.z = iIntValue2;
                return pciVar3.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        Object obj2 = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                int i = this.y;
                int i2 = this.z;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                x9i x9iVar = ((sci) obj2).a;
                this.y = i;
                this.z = i2;
                this.x = true;
                Object objW = x9i.w(x9iVar, "me", i, i2, this);
                return objW == jc3Var ? jc3Var : objW;
            case 1:
                int i3 = this.y;
                int i4 = this.z;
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
                x9i x9iVar2 = ((sci) obj2).a;
                this.y = i3;
                this.z = i4;
                this.x = true;
                Object objX = x9i.x(x9iVar2, "me", i3, i4, this);
                return objX == jc3Var ? jc3Var : objX;
            default:
                int i5 = this.y;
                int i6 = this.z;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ydi ydiVar = ((u68) obj2).h;
                this.y = i5;
                this.z = i6;
                this.x = true;
                bm2 bm2Var = ydiVar.a;
                Object objE = bm2Var.e(qo6.b, "users/{id}/lists", new vmh("me", i5, i6, (byte) 8), new wdi(bm2Var, (byte) 15), this);
                return objE == jc3Var ? jc3Var : objE;
        }
    }
}
