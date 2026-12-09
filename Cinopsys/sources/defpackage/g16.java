package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g16 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public final /* synthetic */ int x;
    public /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g16(h16 h16Var, w86 w86Var, int i, et5 et5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.y = h16Var;
        this.z = w86Var;
        this.x = i;
        this.A = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((g16) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 1:
                return ((g16) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 2:
                ((g16) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 3:
                ((g16) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 4:
                return ((g16) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                ((g16) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        int i = this.x;
        Object obj2 = this.A;
        Object obj3 = this.z;
        switch (b) {
            case 0:
                return new g16((h16) this.y, (w86) obj3, this.x, (et5) obj2, ja3Var);
            case 1:
                g16 g16Var = new g16(this.x, obj3, (Enum) obj2, ja3Var, (byte) 1);
                g16Var.y = obj;
                return g16Var;
            case 2:
                g16 g16Var2 = new g16((Integer) obj3, (String) obj2, i, ja3Var);
                g16Var2.y = obj;
                return g16Var2;
            case 3:
                g16 g16Var3 = new g16(this.x, obj3, (Enum) obj2, ja3Var, (byte) 3);
                g16Var3.y = obj;
                return g16Var3;
            case 4:
                vh9 vh9Var = wh9.Companion;
                g16 g16Var4 = new g16((utg) obj3, (String) obj2, i, ja3Var);
                g16Var4.y = obj;
                return g16Var4;
            default:
                g16 g16Var5 = new g16((u7k) obj3, i, (String) obj2, ja3Var);
                g16Var5.y = obj;
                return g16Var5;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        Object obj2 = this.z;
        woi woiVar = woi.a;
        Object obj3 = this.A;
        int i = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                h16 h16Var = (h16) this.y;
                if (h16Var.s && h16Var.u == ((w86) obj2) && h16Var.a0 == i) {
                    ((et5) obj3).b();
                }
                return woiVar;
            case 1:
                bjd bjdVar = (bjd) this.y;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT poster_url FROM media_cache WHERE tmdb_id = ? AND media_type = ? AND poster_url IS NOT NULL AND poster_url != '' LIMIT 1");
                try {
                    jjdVarF0.e(1, i);
                    jjdVarF0.A(2, ((wh9) obj3).name());
                    String strL = null;
                    if (jjdVarF0.Z() && !jjdVarF0.isNull(0)) {
                        strL = jjdVarF0.L(0);
                        break;
                    }
                    return strL;
                } finally {
                    jjdVarF0.close();
                }
            case 2:
                bjd bjdVar2 = (bjd) this.y;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("UPDATE seasons SET aired_episodes = ? WHERE show_backend_id = ? AND season_number = ?");
                try {
                    Integer num = (Integer) obj2;
                    if (num == null) {
                        jjdVarF1.j(1);
                    } else {
                        jjdVarF1.e(1, num.intValue());
                    }
                    jjdVarF1.A(2, (String) obj3);
                    jjdVarF1.e(3, i);
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
            case 3:
                t3a t3aVar = (t3a) this.y;
                d26.N(obj);
                qpb qpbVarL = zsg.L((wv0) obj3);
                if (i > 0) {
                    Integer num2 = new Integer(i);
                    t3aVar.getClass();
                    t3aVar.f(qpbVarL, num2);
                } else {
                    t3aVar.d(qpbVarL);
                }
                return woiVar;
            case 4:
                utg utgVar = (utg) obj2;
                bjd bjdVar3 = (bjd) this.y;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("\n        SELECT COUNT(*) FROM sync_queue\n        WHERE operation_type = ?\n        AND media_type = ?\n        AND backend_id = ?\n        AND season_number = ?\n    ");
                try {
                    hi2 hi2Var = utgVar.c;
                    jjdVarF2.A(1, "REMOVE_HISTORY");
                    vh9 vh9Var = wh9.Companion;
                    jjdVarF2.A(2, "SEASON");
                    jjdVarF2.A(3, (String) obj3);
                    jjdVarF2.e(4, i);
                    return lra.l(jjdVarF2, jjdVarF2.Z() ? (int) jjdVarF2.getLong(0) : 0);
                } catch (Throwable th) {
                    jjdVarF2.close();
                    throw th;
                }
            default:
                t3a t3aVar2 = (t3a) this.y;
                d26.N(obj);
                t3aVar2.getClass();
                t3aVar2.f(new qpb(u7k.c(i, "calendar_mode")), (String) obj3);
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g16(int i, Object obj, Enum r3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = i;
        this.z = obj;
        this.A = r3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g16(utg utgVar, String str, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 4;
        vh9 vh9Var = wh9.Companion;
        this.z = utgVar;
        this.A = str;
        this.x = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g16(u7k u7kVar, int i, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 5;
        this.z = u7kVar;
        this.x = i;
        this.A = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g16(Integer num, String str, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.z = num;
        this.A = str;
        this.x = i;
    }
}
