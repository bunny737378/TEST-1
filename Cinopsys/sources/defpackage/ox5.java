package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ox5 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Set y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ox5(Set set, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = set;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        t3a t3aVar = (t3a) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((ox5) v(ja3Var, t3aVar)).x(woiVar);
            case 1:
                ((ox5) v(ja3Var, t3aVar)).x(woiVar);
                return woiVar;
            case 2:
                ((ox5) v(ja3Var, t3aVar)).x(woiVar);
                return woiVar;
            case 3:
                ((ox5) v(ja3Var, t3aVar)).x(woiVar);
                return woiVar;
            case 4:
                ((ox5) v(ja3Var, t3aVar)).x(woiVar);
                return woiVar;
            case 5:
                ((ox5) v(ja3Var, t3aVar)).x(woiVar);
                return woiVar;
            case 6:
                ((ox5) v(ja3Var, t3aVar)).x(woiVar);
                return woiVar;
            case 7:
                ((ox5) v(ja3Var, t3aVar)).x(woiVar);
                return woiVar;
            case 8:
                ((ox5) v(ja3Var, t3aVar)).x(woiVar);
                return woiVar;
            case 9:
                ((ox5) v(ja3Var, t3aVar)).x(woiVar);
                return woiVar;
            default:
                ((ox5) v(ja3Var, t3aVar)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Set set = this.y;
        switch (b) {
            case 0:
                ox5 ox5Var = new ox5(set, ja3Var, (byte) 0);
                ox5Var.x = obj;
                return ox5Var;
            case 1:
                ox5 ox5Var2 = new ox5(set, ja3Var, (byte) 1);
                ox5Var2.x = obj;
                return ox5Var2;
            case 2:
                ox5 ox5Var3 = new ox5(set, ja3Var, (byte) 2);
                ox5Var3.x = obj;
                return ox5Var3;
            case 3:
                ox5 ox5Var4 = new ox5(set, ja3Var, (byte) 3);
                ox5Var4.x = obj;
                return ox5Var4;
            case 4:
                ox5 ox5Var5 = new ox5(set, ja3Var, (byte) 4);
                ox5Var5.x = obj;
                return ox5Var5;
            case 5:
                ox5 ox5Var6 = new ox5(set, ja3Var, (byte) 5);
                ox5Var6.x = obj;
                return ox5Var6;
            case 6:
                ox5 ox5Var7 = new ox5(set, ja3Var, (byte) 6);
                ox5Var7.x = obj;
                return ox5Var7;
            case 7:
                ox5 ox5Var8 = new ox5(set, ja3Var, (byte) 7);
                ox5Var8.x = obj;
                return ox5Var8;
            case 8:
                ox5 ox5Var9 = new ox5(set, ja3Var, (byte) 8);
                ox5Var9.x = obj;
                return ox5Var9;
            case 9:
                ox5 ox5Var10 = new ox5(set, ja3Var, (byte) 9);
                ox5Var10.x = obj;
                return ox5Var10;
            default:
                ox5 ox5Var11 = new ox5(set, ja3Var, (byte) 10);
                ox5Var11.x = obj;
                return ox5Var11;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        Set set = this.y;
        switch (b) {
            case 0:
                d26.N(obj);
                t3a t3aVar = (t3a) this.x;
                Set set2 = (Set) t3aVar.c(px5.g);
                if (set2 == null) {
                    return t3aVar;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : set2) {
                    if (!set.contains((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                if (arrayList.isEmpty()) {
                    return t3aVar;
                }
                t3a t3aVarG = t3aVar.g();
                t3aVarG.e(px5.g, cce.l0(set2, arrayList));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    nx5 nx5Var = px5.d;
                    hd7[] hd7VarArr = nx5.a;
                    nx5Var.getClass();
                    t3aVarG.d(new qpb("provider:" + ((String) obj3)));
                }
                return t3aVarG.h();
            case 1:
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                qpb qpbVar = aba.c;
                Set set3 = (Set) t3aVar2.c(qpbVar);
                if (set3 == null) {
                    set3 = tp4.q;
                }
                t3aVar2.f(qpbVar, cce.n0(set3, set));
                return woiVar;
            case 2:
                t3a t3aVar3 = (t3a) this.x;
                d26.N(obj);
                t3aVar3.e(q6c.R, ql2.R0(set, ",", null, null, null, 62));
                return woiVar;
            case 3:
                t3a t3aVar4 = (t3a) this.x;
                d26.N(obj);
                t3aVar4.e(q6c.U, ql2.R0(set, ",", null, null, null, 62));
                return woiVar;
            case 4:
                t3a t3aVar5 = (t3a) this.x;
                d26.N(obj);
                t3aVar5.e(q6c.N, ql2.R0(set, ",", null, null, null, 62));
                return woiVar;
            case 5:
                t3a t3aVar6 = (t3a) this.x;
                d26.N(obj);
                t3aVar6.e(q6c.d0, ql2.R0(set, ",", null, null, null, 62));
                return woiVar;
            case 6:
                t3a t3aVar7 = (t3a) this.x;
                d26.N(obj);
                t3aVar7.e(q6c.P, ql2.R0(set, ",", null, null, null, 62));
                return woiVar;
            case 7:
                t3a t3aVar8 = (t3a) this.x;
                d26.N(obj);
                t3aVar8.e(q6c.S, ql2.R0(set, ",", null, null, null, 62));
                return woiVar;
            case 8:
                t3a t3aVar9 = (t3a) this.x;
                d26.N(obj);
                t3aVar9.e(q6c.Q, ql2.R0(set, ",", null, null, null, 62));
                return woiVar;
            case 9:
                t3a t3aVar10 = (t3a) this.x;
                d26.N(obj);
                t3aVar10.e(q6c.T, ql2.R0(set, ",", null, null, null, 62));
                return woiVar;
            default:
                t3a t3aVar11 = (t3a) this.x;
                d26.N(obj);
                t3aVar11.e(q6c.M, ql2.R0(set, ",", null, null, null, 62));
                return woiVar;
        }
    }
}
