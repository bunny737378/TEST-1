package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class d3e extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ z3e y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d3e(z3e z3eVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = z3eVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((d3e) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((d3e) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                d3e d3eVar = new d3e(this.y, (ja3) obj2, (byte) 2);
                d3eVar.x = zBooleanValue;
                d3eVar.x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        z3e z3eVar = this.y;
        switch (b) {
            case 0:
                return new d3e(z3eVar, ja3Var, (byte) 0);
            case 1:
                return new d3e(z3eVar, ja3Var, (byte) 1);
            default:
                d3e d3eVar = new d3e(z3eVar, ja3Var, (byte) 2);
                d3eVar.x = ((Boolean) obj).booleanValue();
                return d3eVar;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        z3e z3eVar = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    Serializable serializableM = z3eVar.m(this);
                    return serializableM == jc3Var ? jc3Var : serializableM;
                }
                if (z) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    Serializable serializableN = z3eVar.n(this);
                    return serializableN == jc3Var ? jc3Var : serializableN;
                }
                if (z2) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z3 = this.x;
                d26.N(obj);
                n5g n5gVar = z3eVar.J;
                boolean z4 = ((p2e) n5gVar.getValue()).q != z3;
                while (true) {
                    Object value = n5gVar.getValue();
                    boolean z5 = z3;
                    if (n5gVar.i(value, p2e.a((p2e) value, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, z5, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -131073, 16383))) {
                        if (z4) {
                            z3eVar.D();
                        }
                        return woi.a;
                    }
                    z3 = z5;
                }
                break;
        }
    }
}
