package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class kc8 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ vc8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kc8(String str, vc8 vc8Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = vc8Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        t3a t3aVar = (t3a) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((kc8) v(ja3Var, t3aVar)).x(woiVar);
                break;
            case 1:
                ((kc8) v(ja3Var, t3aVar)).x(woiVar);
                break;
            default:
                ((kc8) v(ja3Var, t3aVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        vc8 vc8Var = this.z;
        String str = this.y;
        switch (b) {
            case 0:
                kc8 kc8Var = new kc8(str, vc8Var, ja3Var, (byte) 0);
                kc8Var.x = obj;
                return kc8Var;
            case 1:
                kc8 kc8Var2 = new kc8(str, vc8Var, ja3Var, (byte) 1);
                kc8Var2.x = obj;
                return kc8Var2;
            default:
                kc8 kc8Var3 = new kc8(str, vc8Var, ja3Var, (byte) 2);
                kc8Var3.x = obj;
                return kc8Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        String strR;
        String string;
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.y;
        vc8 vc8Var = this.z;
        switch (b) {
            case 0:
                qpb qpbVar = vc8Var.d;
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                if (str == null || xcg.X0(str)) {
                    t3aVar.d(qpbVar);
                } else {
                    ArrayList arrayList = vc8.j;
                    t3aVar.e(qpbVar, ul8.y(160, xcg.y1(str).toString()));
                }
                break;
            case 1:
                qpb qpbVar2 = vc8Var.b;
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                if (str == null || xcg.X0(str)) {
                    t3aVar2.d(qpbVar2);
                } else {
                    ArrayList arrayList2 = vc8.j;
                    t3aVar2.e(qpbVar2, ul8.y(30, xcg.y1(str).toString()));
                }
                break;
            default:
                qpb qpbVar3 = vc8Var.c;
                t3a t3aVar3 = (t3a) this.x;
                d26.N(obj);
                if (str == null || (string = xcg.y1(str).toString()) == null) {
                    strR = null;
                } else {
                    String strF1 = xcg.f1(string, "@");
                    ArrayList arrayList3 = vc8.j;
                    strR = ul8.r(strF1);
                }
                if (strR == null || xcg.X0(strR)) {
                    t3aVar3.d(qpbVar3);
                } else {
                    t3aVar3.e(qpbVar3, strR);
                }
                break;
        }
        return woiVar;
    }
}
