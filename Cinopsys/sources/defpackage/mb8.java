package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mb8 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ String B;
    public final /* synthetic */ String C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ byte w = 1;
    public /* synthetic */ Object x;
    public final /* synthetic */ Double y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb8(Double d, Integer num, String str, Integer num2, String str2, String str3, String str4, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = d;
        this.D = num;
        this.z = str;
        this.E = num2;
        this.A = str2;
        this.B = str3;
        this.C = str4;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((mb8) v(ja3Var, bjdVar)).x(woiVar);
                break;
            default:
                ((mb8) v(ja3Var, bjdVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.E;
        Object obj3 = this.D;
        switch (b) {
            case 0:
                mb8 mb8Var = new mb8(this.z, this.A, this.y, this.B, this.C, (ob8) obj3, (wh9) obj2, ja3Var);
                mb8Var.x = obj;
                return mb8Var;
            default:
                String str = this.B;
                String str2 = this.C;
                mb8 mb8Var2 = new mb8(this.y, (Integer) obj3, this.z, (Integer) obj2, this.A, str, str2, ja3Var);
                mb8Var2.x = obj;
                return mb8Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.C;
        Object obj2 = this.E;
        String str2 = this.z;
        Double d = this.y;
        String str3 = this.A;
        String str4 = this.B;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        UPDATE local_list_items SET poster_url = ?, overview = ?,\n        rating = ?, release_date = ?\n        WHERE backend_id = ? AND media_type = ?\n    ");
                try {
                    if (str2 == null) {
                        jjdVarF0.j(1);
                    } else {
                        jjdVarF0.A(1, str2);
                    }
                    if (str3 == null) {
                        jjdVarF0.j(2);
                    } else {
                        jjdVarF0.A(2, str3);
                    }
                    if (d == null) {
                        jjdVarF0.j(3);
                    } else {
                        jjdVarF0.h(d.doubleValue(), 3);
                    }
                    if (str4 == null) {
                        jjdVarF0.j(4);
                    } else {
                        jjdVarF0.A(4, str4);
                    }
                    jjdVarF0.A(5, str);
                    jjdVarF0.A(6, hi2.j((wh9) obj2));
                    jjdVarF0.Z();
                    jjdVarF0.close();
                    return woiVar;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            default:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        UPDATE shows SET\n            rating = COALESCE(?, rating),\n            aired_episodes = COALESCE(?, aired_episodes),\n            status = COALESCE(?, status),\n            runtime = COALESCE(?, runtime),\n            title = CASE WHEN ? IS NOT NULL AND ? != '' THEN ? ELSE title END,\n            english_title = CASE WHEN ? IS NOT NULL AND ? != '' THEN ? ELSE english_title END\n        WHERE backend_id = ?\n        ");
                try {
                    if (d == null) {
                        jjdVarF1.j(1);
                    } else {
                        jjdVarF1.h(d.doubleValue(), 1);
                    }
                    Integer num = (Integer) this.D;
                    if (num == null) {
                        jjdVarF1.j(2);
                    } else {
                        jjdVarF1.e(2, num.intValue());
                    }
                    if (str2 == null) {
                        jjdVarF1.j(3);
                    } else {
                        jjdVarF1.A(3, str2);
                    }
                    Integer num2 = (Integer) obj2;
                    if (num2 == null) {
                        jjdVarF1.j(4);
                    } else {
                        jjdVarF1.e(4, num2.intValue());
                    }
                    if (str3 == null) {
                        jjdVarF1.j(5);
                    } else {
                        jjdVarF1.A(5, str3);
                    }
                    if (str3 == null) {
                        jjdVarF1.j(6);
                    } else {
                        jjdVarF1.A(6, str3);
                    }
                    if (str3 == null) {
                        jjdVarF1.j(7);
                    } else {
                        jjdVarF1.A(7, str3);
                    }
                    if (str4 == null) {
                        jjdVarF1.j(8);
                    } else {
                        jjdVarF1.A(8, str4);
                    }
                    if (str4 == null) {
                        jjdVarF1.j(9);
                    } else {
                        jjdVarF1.A(9, str4);
                    }
                    if (str4 == null) {
                        jjdVarF1.j(10);
                    } else {
                        jjdVarF1.A(10, str4);
                    }
                    jjdVarF1.A(11, str);
                    jjdVarF1.Z();
                    jjdVarF1.close();
                    return woiVar;
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb8(String str, String str2, Double d, String str3, String str4, ob8 ob8Var, wh9 wh9Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = str;
        this.A = str2;
        this.y = d;
        this.B = str3;
        this.C = str4;
        this.D = ob8Var;
        this.E = wh9Var;
    }
}
