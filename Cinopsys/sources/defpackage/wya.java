package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class wya extends ojg implements wt5 {
    public final /* synthetic */ pzi A;
    public final /* synthetic */ byte w;
    public /* synthetic */ String x;
    public /* synthetic */ wv0 y;
    public /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wya(pzi pziVar, ja3 ja3Var, byte b) {
        super(4, ja3Var);
        this.w = b;
        this.A = pziVar;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.w;
        woi woiVar = woi.a;
        pzi pziVar = this.A;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                wya wyaVar = new wya((qza) pziVar, (ja3) obj4, (byte) 0);
                wyaVar.y = (wv0) obj;
                wyaVar.z = zBooleanValue;
                wyaVar.x = (String) obj3;
                return wyaVar.x(woiVar);
            default:
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                wya wyaVar2 = new wya((i7d) pziVar, (ja3) obj4, (byte) 1);
                wyaVar2.x = (String) obj;
                wyaVar2.y = (wv0) obj2;
                wyaVar2.z = zBooleanValue2;
                return wyaVar2.x(woiVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z;
        byte b = this.w;
        pzi pziVar = this.A;
        switch (b) {
            case 0:
                wv0 wv0Var = this.y;
                boolean z2 = this.z;
                String str = this.x;
                d26.N(obj);
                if (!z2 || eyb.a(str).contains(cyb.z)) {
                    z = false;
                } else {
                    gw0 gw0Var = ((qza) pziVar).k;
                    Set set = gw0.b;
                    if (gw0Var.b(wv0Var, ty1.g0, null)) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                return new k3b(wv0Var, Boolean.valueOf(z));
            default:
                String str2 = this.x;
                wv0 wv0Var2 = this.y;
                boolean z3 = this.z;
                d26.N(obj);
                mx6 mx6VarH0 = ayc.h0(eyb.b(str2));
                i7d i7dVar = (i7d) pziVar;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : mx6VarH0) {
                    if (i7dVar.e((cyb) obj2, wv0Var2, z3)) {
                        arrayList.add(obj2);
                    }
                }
                return new k3b(mx6VarH0, ayc.h0(arrayList));
        }
    }
}
