package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class w01 extends ojg implements xt5 {
    public /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public /* synthetic */ Object y;
    public /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w01(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.xt5
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        byte b = this.w;
        woi woiVar = woi.a;
        int i = 5;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                w01 w01Var = new w01(i, (ja3) obj5, (byte) 0);
                w01Var.x = (v2) obj;
                w01Var.y = (wv0) obj2;
                w01Var.z = zBooleanValue;
                w01Var.A = (Set) obj4;
                return w01Var.x(woiVar);
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                w01 w01Var2 = new w01(i, (ja3) obj5, (byte) 1);
                w01Var2.x = (v2) obj;
                w01Var2.y = (wv0) obj2;
                w01Var2.z = zBooleanValue2;
                w01Var2.A = (Set) obj4;
                return w01Var2.x(woiVar);
            default:
                boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
                w01 w01Var3 = new w01(i, (ja3) obj5, (byte) 2);
                w01Var3.x = (k3b) obj;
                w01Var3.y = (ze) obj2;
                w01Var3.A = (li8) obj3;
                w01Var3.z = zBooleanValue3;
                return w01Var3.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                v2 v2Var = (v2) this.x;
                wv0 wv0Var = (wv0) this.y;
                boolean z = this.z;
                Set set = (Set) this.A;
                d26.N(obj);
                return new rkg(wv0Var, v2Var, z, ayc.m0(set));
            case 1:
                v2 v2Var2 = (v2) this.x;
                wv0 wv0Var2 = (wv0) this.y;
                boolean z2 = this.z;
                Set set2 = (Set) this.A;
                d26.N(obj);
                return new rkg(wv0Var2, v2Var2, z2, ayc.m0(set2));
            default:
                k3b k3bVar = (k3b) this.x;
                ze zeVar = (ze) this.y;
                li8 li8Var = (li8) this.A;
                boolean z3 = this.z;
                d26.N(obj);
                a7a a7aVar = (a7a) k3bVar.q;
                boolean zBooleanValue = ((Boolean) k3bVar.t).booleanValue();
                r6a r6aVar = a7aVar.a;
                return new ki8(r6aVar.a, r6aVar.b, zBooleanValue, zeVar, li8Var.a, z3, 1984);
        }
    }
}
