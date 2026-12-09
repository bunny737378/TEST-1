package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nb8 extends ojg implements ut5 {
    public final /* synthetic */ long A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w = 0;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb8(long j, String str, ob8 ob8Var, wh9 wh9Var, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = j;
        this.y = str;
        this.B = ob8Var;
        this.C = wh9Var;
        this.z = str2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((nb8) v(ja3Var, bjdVar)).x(woiVar);
                break;
            case 1:
                ((nb8) v(ja3Var, bjdVar)).x(woiVar);
                break;
            default:
                ((nb8) v(ja3Var, bjdVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.C;
        Object obj3 = this.B;
        switch (b) {
            case 0:
                String str = this.z;
                nb8 nb8Var = new nb8(this.A, this.y, (ob8) obj3, (wh9) obj2, str, ja3Var);
                nb8Var.x = obj;
                return nb8Var;
            case 1:
                long j = this.A;
                nb8 nb8Var2 = new nb8(this.y, (Integer) obj3, this.z, (String) obj2, j, ja3Var);
                nb8Var2.x = obj;
                return nb8Var2;
            default:
                long j2 = this.A;
                nb8 nb8Var3 = new nb8(this.y, this.z, (String) obj3, (String) obj2, j2, ja3Var);
                nb8Var3.x = obj;
                return nb8Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        Object obj2 = this.B;
        woi woiVar = woi.a;
        long j = this.A;
        Object obj3 = this.C;
        String str = this.z;
        String str2 = this.y;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        UPDATE local_list_items\n        SET rank = ?\n        WHERE list_local_id = ?\n        AND media_type = ?\n        AND backend_id = ?\n    ");
                try {
                    jjdVarF0.e(1, j);
                    jjdVarF0.A(2, str2);
                    jjdVarF0.A(3, hi2.j((wh9) obj3));
                    jjdVarF0.A(4, str);
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        UPDATE people SET\n            backend_id = COALESCE(?, backend_id),\n            tmdb_id = COALESCE(?, tmdb_id),\n            imdb_id = COALESCE(?, imdb_id),\n            slug = COALESCE(?, slug)\n        WHERE id = ?\n        ");
                try {
                    if (str2 == null) {
                        jjdVarF1.j(1);
                    } else {
                        jjdVarF1.A(1, str2);
                    }
                    Integer num = (Integer) obj2;
                    if (num == null) {
                        jjdVarF1.j(2);
                    } else {
                        jjdVarF1.e(2, num.intValue());
                    }
                    if (str == null) {
                        jjdVarF1.j(3);
                    } else {
                        jjdVarF1.A(3, str);
                    }
                    String str3 = (String) obj3;
                    if (str3 == null) {
                        jjdVarF1.j(4);
                    } else {
                        jjdVarF1.A(4, str3);
                    }
                    jjdVarF1.e(5, j);
                    jjdVarF1.Z();
                    jjdVarF1.close();
                    return woiVar;
                } catch (Throwable th) {
                    jjdVarF1.close();
                    throw th;
                }
            default:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0("\n        UPDATE people SET\n            name = CASE WHEN ? = '' THEN name ELSE ? END,\n            headshot_url = COALESCE(?, headshot_url),\n            known_for = COALESCE(?, known_for),\n            birthday = COALESCE(?, birthday)\n        WHERE id = ?\n        ");
                try {
                    jjdVarF2.A(1, str2);
                    jjdVarF2.A(2, str2);
                    if (str == null) {
                        jjdVarF2.j(3);
                    } else {
                        jjdVarF2.A(3, str);
                    }
                    String str4 = (String) obj2;
                    if (str4 == null) {
                        jjdVarF2.j(4);
                    } else {
                        jjdVarF2.A(4, str4);
                    }
                    String str5 = (String) obj3;
                    if (str5 == null) {
                        jjdVarF2.j(5);
                    } else {
                        jjdVarF2.A(5, str5);
                    }
                    jjdVarF2.e(6, j);
                    jjdVarF2.Z();
                    return woiVar;
                } finally {
                    jjdVarF2.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb8(String str, Integer num, String str2, String str3, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = str;
        this.B = num;
        this.z = str2;
        this.C = str3;
        this.A = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb8(String str, String str2, String str3, String str4, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = str;
        this.z = str2;
        this.B = str3;
        this.C = str4;
        this.A = j;
    }
}
