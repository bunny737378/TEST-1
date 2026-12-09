package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class oqg extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ zsg y;
    public final /* synthetic */ wv0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oqg(boolean z, zsg zsgVar, wv0 wv0Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 4;
        this.A = z;
        this.y = zsgVar;
        this.z = wv0Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        t3a t3aVar = (t3a) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((oqg) v(ja3Var, t3aVar)).x(woiVar);
                break;
            case 1:
                ((oqg) v(ja3Var, t3aVar)).x(woiVar);
                break;
            case 2:
                ((oqg) v(ja3Var, t3aVar)).x(woiVar);
                break;
            case 3:
                ((oqg) v(ja3Var, t3aVar)).x(woiVar);
                break;
            case 4:
                ((oqg) v(ja3Var, t3aVar)).x(woiVar);
                break;
            default:
                ((oqg) v(ja3Var, t3aVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                oqg oqgVar = new oqg(this.y, this.z, this.A, ja3Var, (byte) 0);
                oqgVar.x = obj;
                return oqgVar;
            case 1:
                oqg oqgVar2 = new oqg(this.y, this.z, this.A, ja3Var, (byte) 1);
                oqgVar2.x = obj;
                return oqgVar2;
            case 2:
                oqg oqgVar3 = new oqg(this.y, this.z, this.A, ja3Var, (byte) 2);
                oqgVar3.x = obj;
                return oqgVar3;
            case 3:
                oqg oqgVar4 = new oqg(this.y, this.z, this.A, ja3Var, (byte) 3);
                oqgVar4.x = obj;
                return oqgVar4;
            case 4:
                oqg oqgVar5 = new oqg(this.A, this.y, this.z, ja3Var);
                oqgVar5.x = obj;
                return oqgVar5;
            default:
                oqg oqgVar6 = new oqg(this.y, this.z, this.A, ja3Var, (byte) 5);
                oqgVar6.x = obj;
                return oqgVar6;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        boolean z = this.A;
        wv0 wv0Var = this.z;
        t3a t3aVar = (t3a) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                qpb qpbVar = zsg.p;
                wv0Var.getClass();
                String lowerCase = wv0Var.name().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                qpb qpbVar2 = new qpb(lowerCase.concat("_copy_activity"));
                Boolean boolValueOf = Boolean.valueOf(z);
                t3aVar.getClass();
                t3aVar.f(qpbVar2, boolValueOf);
                break;
            case 1:
                d26.N(obj);
                t3aVar.d(zsg.p(wv0Var));
                qpb qpbVarQ = zsg.q(wv0Var);
                if (!z) {
                    t3aVar.d(qpbVarQ);
                } else {
                    t3aVar.f(qpbVarQ, Boolean.TRUE);
                }
                break;
            case 2:
                d26.N(obj);
                qpb qpbVarA = zsg.A(wv0Var);
                Boolean boolValueOf2 = Boolean.valueOf(z);
                t3aVar.getClass();
                t3aVar.f(qpbVarA, boolValueOf2);
                break;
            case 3:
                d26.N(obj);
                qpb qpbVar3 = zsg.p;
                wv0Var.getClass();
                String lowerCase2 = wv0Var.name().toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                qpb qpbVar4 = new qpb(lowerCase2.concat("_instant_sync"));
                Boolean boolValueOf3 = Boolean.valueOf(z);
                t3aVar.getClass();
                t3aVar.f(qpbVar4, boolValueOf3);
                break;
            case 4:
                d26.N(obj);
                qpb qpbVarI = zsg.I(wv0Var);
                if (!z) {
                    t3aVar.d(qpbVarI);
                } else {
                    Boolean bool = Boolean.TRUE;
                    t3aVar.getClass();
                    t3aVar.f(qpbVarI, bool);
                }
                break;
            default:
                d26.N(obj);
                qpb qpbVarZ0 = zsg.z0(wv0Var);
                Boolean boolValueOf4 = Boolean.valueOf(z);
                t3aVar.getClass();
                t3aVar.f(qpbVarZ0, boolValueOf4);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oqg(zsg zsgVar, wv0 wv0Var, boolean z, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = zsgVar;
        this.z = wv0Var;
        this.A = z;
    }
}
