package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u41 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ long y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u41(long j, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = j;
        this.z = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((u41) v((ja3) obj2, (t3a) obj)).x(woiVar);
                break;
            case 1:
                ((u41) v((ja3) obj2, (bjd) obj)).x(woiVar);
                break;
            case 2:
                ((u41) v((ja3) obj2, (bjd) obj)).x(woiVar);
                break;
            case 3:
                ((u41) v((ja3) obj2, (bjd) obj)).x(woiVar);
                break;
            case 4:
                ((u41) v((ja3) obj2, (bjd) obj)).x(woiVar);
                break;
            case 5:
                ((u41) v((ja3) obj2, (bjd) obj)).x(woiVar);
                break;
            default:
                ((u41) v((ja3) obj2, (bjd) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                u41 u41Var = new u41(this.y, this.z, ja3Var, (byte) 0);
                u41Var.x = obj;
                return u41Var;
            case 1:
                u41 u41Var2 = new u41(this.y, this.z, ja3Var, (byte) 1);
                u41Var2.x = obj;
                return u41Var2;
            case 2:
                u41 u41Var3 = new u41(this.z, this.y, ja3Var, (byte) 2);
                u41Var3.x = obj;
                return u41Var3;
            case 3:
                u41 u41Var4 = new u41(this.y, this.z, ja3Var, (byte) 3);
                u41Var4.x = obj;
                return u41Var4;
            case 4:
                u41 u41Var5 = new u41(this.z, this.y, ja3Var, (byte) 4);
                u41Var5.x = obj;
                return u41Var5;
            case 5:
                u41 u41Var6 = new u41(this.z, this.y, ja3Var, (byte) 5);
                u41Var6.x = obj;
                return u41Var6;
            default:
                u41 u41Var7 = new u41(this.z, this.y, ja3Var, (byte) 6);
                u41Var7.x = obj;
                return u41Var7;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        long j = this.y;
        String str = this.z;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                t3a t3aVar = (t3a) obj2;
                d26.N(obj);
                b3.s(j, t3aVar, n61.u);
                qpb qpbVar = n61.v;
                if (!e77.i(t3aVar.c(qpbVar), "NEEDS_CONSENT")) {
                    t3aVar.e(qpbVar, str);
                }
                qpb qpbVar2 = n61.w;
                Integer num = (Integer) t3aVar.c(qpbVar2);
                t3aVar.e(qpbVar2, new Integer((num != null ? num.intValue() : 0) + 1));
                return woiVar;
            case 1:
                d26.N(obj);
                jjd jjdVarF0 = ((bjd) obj2).f0("UPDATE movies SET metadata_refreshed_at = ? WHERE backend_id = ?");
                try {
                    jjdVarF0.e(1, j);
                    jjdVarF0.A(2, str);
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            case 2:
                d26.N(obj);
                jjd jjdVarF1 = ((bjd) obj2).f0("UPDATE notes SET backend_note_id = ? WHERE id = ?");
                try {
                    jjdVarF1.A(1, str);
                    jjdVarF1.e(2, j);
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
            case 3:
                d26.N(obj);
                jjd jjdVarF2 = ((bjd) obj2).f0("UPDATE shows SET metadata_refreshed_at = ? WHERE backend_id = ?");
                try {
                    jjdVarF2.e(1, j);
                    jjdVarF2.A(2, str);
                    jjdVarF2.Z();
                    return woiVar;
                } finally {
                    jjdVarF2.close();
                }
            case 4:
                d26.N(obj);
                jjd jjdVarF3 = ((bjd) obj2).f0("UPDATE sync_queue SET payload = ?, last_error = NULL WHERE id = ?");
                try {
                    jjdVarF3.A(1, str);
                    jjdVarF3.e(2, j);
                    jjdVarF3.Z();
                    return woiVar;
                } finally {
                    jjdVarF3.close();
                }
            case 5:
                d26.N(obj);
                jjd jjdVarF4 = ((bjd) obj2).f0("UPDATE sync_queue SET retry_count = retry_count + 1, last_error = ? WHERE id = ?");
                try {
                    if (str == null) {
                        jjdVarF4.j(1);
                    } else {
                        jjdVarF4.A(1, str);
                    }
                    jjdVarF4.e(2, j);
                    jjdVarF4.Z();
                    jjdVarF4.close();
                    return woiVar;
                } catch (Throwable th) {
                    jjdVarF4.close();
                    throw th;
                }
            default:
                d26.N(obj);
                jjd jjdVarF5 = ((bjd) obj2).f0("UPDATE watch_history SET backend_history_id = ?, provenance = 'SYNCED' WHERE id = ?");
                try {
                    jjdVarF5.A(1, str);
                    jjdVarF5.e(2, j);
                    jjdVarF5.Z();
                    return woiVar;
                } finally {
                    jjdVarF5.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u41(String str, long j, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = str;
        this.y = j;
    }
}
