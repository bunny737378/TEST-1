package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class su9 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su9(zsg zsgVar, wv0 wv0Var, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.y = zsgVar;
        this.A = wv0Var;
        this.z = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((su9) v((ja3) obj2, (bjd) obj)).x(woiVar);
                break;
            case 1:
                ((su9) v((ja3) obj2, (bjd) obj)).x(woiVar);
                break;
            default:
                ((su9) v((ja3) obj2, (t3a) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.A;
        Object obj3 = this.y;
        switch (b) {
            case 0:
                su9 su9Var = new su9((String) obj3, this.z, (List) obj2, ja3Var, (byte) 0);
                su9Var.x = obj;
                return su9Var;
            case 1:
                su9 su9Var2 = new su9((String) obj3, this.z, (List) obj2, ja3Var, (byte) 1);
                su9Var2.x = obj;
                return su9Var2;
            default:
                su9 su9Var3 = new su9((zsg) obj3, (wv0) obj2, this.z, ja3Var);
                su9Var3.x = obj;
                return su9Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        int i = 2;
        Object obj2 = this.y;
        woi woiVar = woi.a;
        long j = this.z;
        Object obj3 = this.A;
        Object obj4 = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = ((bjd) obj4).f0((String) obj2);
                try {
                    jjdVarF0.e(1, j);
                    Iterator it = ((List) obj3).iterator();
                    while (it.hasNext()) {
                        jjdVarF0.A(i, (String) it.next());
                        i++;
                    }
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = ((bjd) obj4).f0((String) obj2);
                try {
                    jjdVarF1.e(1, j);
                    Iterator it2 = ((List) obj3).iterator();
                    while (it2.hasNext()) {
                        jjdVarF1.e(i, ((Number) it2.next()).longValue());
                        i++;
                    }
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
            default:
                t3a t3aVar = (t3a) obj4;
                d26.N(obj);
                qpb qpbVar = zsg.p;
                qpb qpbVar2 = new qpb(bjb.p("db_recreated_at_", ((wv0) obj3).name()));
                Long l = new Long(j);
                t3aVar.getClass();
                t3aVar.f(qpbVar2, l);
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ su9(String str, long j, List list, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = j;
        this.A = list;
    }
}
