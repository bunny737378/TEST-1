package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class cm8 extends ojg implements ut5 {
    public final /* synthetic */ long A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm8(String str, Integer num, Integer num2, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 5;
        this.y = str;
        this.B = num;
        this.z = num2;
        this.A = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((cm8) v((ja3) obj2, (t3a) obj)).x(woiVar);
                break;
            case 1:
                ((cm8) v((ja3) obj2, (t3a) obj)).x(woiVar);
                break;
            case 2:
                ((cm8) v((ja3) obj2, (t3a) obj)).x(woiVar);
                break;
            case 3:
                ((cm8) v((ja3) obj2, (t3a) obj)).x(woiVar);
                break;
            case 4:
                ((cm8) v((ja3) obj2, (t3a) obj)).x(woiVar);
                break;
            case 5:
                ((cm8) v((ja3) obj2, (bjd) obj)).x(woiVar);
                break;
            default:
                ((cm8) v((ja3) obj2, (t3a) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.z;
        Object obj3 = this.y;
        Object obj4 = this.B;
        switch (b) {
            case 0:
                cm8 cm8Var = new cm8((jm8) obj4, (String) obj3, (String) obj2, this.A, ja3Var, (byte) 0);
                cm8Var.x = obj;
                return cm8Var;
            case 1:
                cm8 cm8Var2 = new cm8((t4f) obj4, (String) obj3, (String) obj2, this.A, ja3Var, (byte) 1);
                cm8Var2.x = obj;
                return cm8Var2;
            case 2:
                cm8 cm8Var3 = new cm8((zsg) obj4, (wv0) obj3, (Set) obj2, this.A, ja3Var, (byte) 2);
                cm8Var3.x = obj;
                return cm8Var3;
            case 3:
                cm8 cm8Var4 = new cm8((zsg) obj4, (wv0) obj3, (q21) obj2, this.A, ja3Var, (byte) 3);
                cm8Var4.x = obj;
                return cm8Var4;
            case 4:
                cm8 cm8Var5 = new cm8((lth) obj4, (String) obj3, (String) obj2, this.A, ja3Var, (byte) 4);
                cm8Var5.x = obj;
                return cm8Var5;
            case 5:
                cm8 cm8Var6 = new cm8((String) obj3, (Integer) obj4, (Integer) obj2, this.A, ja3Var);
                cm8Var6.x = obj;
                return cm8Var6;
            default:
                cm8 cm8Var7 = new cm8((mbj) obj4, (String) obj3, (String) obj2, this.A, ja3Var, (byte) 6);
                cm8Var7.x = obj;
                return cm8Var7;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        Set set = tp4.q;
        Object obj2 = this.B;
        woi woiVar = woi.a;
        long j = this.A;
        Object obj3 = this.z;
        Object obj4 = this.y;
        Object obj5 = this.x;
        switch (b) {
            case 0:
                t3a t3aVar = (t3a) obj5;
                d26.N(obj);
                jm8 jm8Var = (jm8) obj2;
                t3aVar.e(jm8Var.b, (String) obj4);
                t3aVar.e(jm8Var.p, (String) obj3);
                b3.s(j, t3aVar, jm8Var.q);
                return woiVar;
            case 1:
                t3a t3aVar2 = (t3a) obj5;
                d26.N(obj);
                t4f t4fVar = (t4f) obj2;
                t3aVar2.e(t4fVar.b, (String) obj4);
                t3aVar2.e(t4fVar.q, (String) obj3);
                b3.s(j, t3aVar2, t4fVar.r);
                return woiVar;
            case 2:
                t3a t3aVar3 = (t3a) obj5;
                d26.N(obj);
                wv0 wv0Var = (wv0) obj4;
                qpb qpbVarS = zsg.S(wv0Var);
                Set set2 = (Set) obj3;
                if (!set2.isEmpty()) {
                    Set set3 = (Set) t3aVar3.c(qpbVarS);
                    if (set3 != null) {
                        set = set3;
                    }
                    t3aVar3.f(qpbVarS, cce.n0(set, set2));
                }
                if (t3aVar3.c(zsg.T(wv0Var)) == null) {
                    t3aVar3.f(zsg.T(wv0Var), new Long(j));
                }
                return woiVar;
            case 3:
                t3a t3aVar4 = (t3a) obj5;
                d26.N(obj);
                wv0 wv0Var2 = (wv0) obj4;
                Set set4 = (Set) t3aVar4.c(zsg.S(wv0Var2));
                if (set4 != null) {
                    set = set4;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                q21 q21Var = (q21) obj3;
                for (Object obj6 : set) {
                    if (((Boolean) q21Var.j(obj6)).booleanValue()) {
                        linkedHashSet.add(obj6);
                    }
                }
                if (linkedHashSet.isEmpty()) {
                    t3aVar4.d(zsg.S(wv0Var2));
                    t3aVar4.d(zsg.T(wv0Var2));
                } else {
                    t3aVar4.f(zsg.S(wv0Var2), linkedHashSet);
                    t3aVar4.f(zsg.T(wv0Var2), new Long(j));
                }
                return woiVar;
            case 4:
                t3a t3aVar5 = (t3a) obj5;
                d26.N(obj);
                lth lthVar = (lth) obj2;
                t3aVar5.e(lthVar.b, (String) obj4);
                t3aVar5.e(lthVar.p, (String) obj3);
                b3.s(j, t3aVar5, lthVar.q);
                return woiVar;
            case 5:
                d26.N(obj);
                jjd jjdVarF0 = ((bjd) obj5).f0("\n        UPDATE user_comments SET gif_url = ?, gif_width = ?, gif_height = ?\n        WHERE comment_id = ?\n        ");
                try {
                    String str = (String) obj4;
                    if (str == null) {
                        jjdVarF0.j(1);
                    } else {
                        jjdVarF0.A(1, str);
                    }
                    Integer num = (Integer) obj2;
                    if (num == null) {
                        jjdVarF0.j(2);
                    } else {
                        jjdVarF0.e(2, num.intValue());
                    }
                    Integer num2 = (Integer) obj3;
                    if (num2 == null) {
                        jjdVarF0.j(3);
                    } else {
                        jjdVarF0.e(3, num2.intValue());
                    }
                    jjdVarF0.e(4, j);
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            default:
                t3a t3aVar6 = (t3a) obj5;
                d26.N(obj);
                mbj mbjVar = (mbj) obj2;
                t3aVar6.e(mbjVar.b, (String) obj4);
                t3aVar6.e(mbjVar.p, (String) obj3);
                b3.s(j, t3aVar6, mbjVar.q);
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cm8(Object obj, Object obj2, Object obj3, long j, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.B = obj;
        this.y = obj2;
        this.z = obj3;
        this.A = j;
    }
}
