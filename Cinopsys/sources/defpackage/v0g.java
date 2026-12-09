package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class v0g extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ w0g y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v0g(w0g w0gVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = w0gVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((v0g) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        w0g w0gVar = this.y;
        switch (b) {
            case 0:
                v0g v0gVar = new v0g(w0gVar, ja3Var, (byte) 0);
                v0gVar.x = obj;
                return v0gVar;
            case 1:
                v0g v0gVar2 = new v0g(w0gVar, ja3Var, (byte) 1);
                v0gVar2.x = obj;
                return v0gVar2;
            case 2:
                v0g v0gVar3 = new v0g(w0gVar, ja3Var, (byte) 2);
                v0gVar3.x = obj;
                return v0gVar3;
            case 3:
                v0g v0gVar4 = new v0g(w0gVar, ja3Var, (byte) 3);
                v0gVar4.x = obj;
                return v0gVar4;
            default:
                v0g v0gVar5 = new v0g(w0gVar, ja3Var, (byte) 4);
                v0gVar5.x = obj;
                return v0gVar5;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        w0g w0gVar = this.y;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT COUNT(*) FROM social_relationships WHERE relationship_type = ?");
                try {
                    l2d l2dVar = l2d.q;
                    w0gVar.getClass();
                    jjdVarF0.A(1, w0g.a(l2dVar));
                    return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        SELECT f.* FROM social_relationships f\n        WHERE f.relationship_type = 'FOLLOWING'\n        AND f.user_slug IN (\n            SELECT user_slug FROM social_relationships WHERE relationship_type = 'FOLLOWER'\n        )\n        ORDER BY f.relationship_at DESC\n    ");
                try {
                    int iP = dtk.p(jjdVarF1, "relationship_type");
                    int iP2 = dtk.p(jjdVarF1, "user_slug");
                    int iP3 = dtk.p(jjdVarF1, "username");
                    int iP4 = dtk.p(jjdVarF1, "display_name");
                    int iP5 = dtk.p(jjdVarF1, "avatar_url");
                    int iP6 = dtk.p(jjdVarF1, "is_vip");
                    int iP7 = dtk.p(jjdVarF1, "relationship_at");
                    int iP8 = dtk.p(jjdVarF1, "cached_at");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF1.Z()) {
                        String strL = jjdVarF1.L(iP);
                        w0gVar.getClass();
                        arrayList.add(new x0g(w0g.b(strL), jjdVarF1.L(iP2), jjdVarF1.L(iP3), jjdVarF1.isNull(iP4) ? null : jjdVarF1.L(iP4), jjdVarF1.isNull(iP5) ? null : jjdVarF1.L(iP5), ((int) jjdVarF1.getLong(iP6)) != 0, jjdVarF1.L(iP7), jjdVarF1.getLong(iP8)));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF1.close();
                }
            case 2:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0("SELECT * FROM social_relationships WHERE relationship_type = 'FOLLOWER' ORDER BY relationship_at DESC");
                try {
                    int iP9 = dtk.p(jjdVarF2, "relationship_type");
                    int iP10 = dtk.p(jjdVarF2, "user_slug");
                    int iP11 = dtk.p(jjdVarF2, "username");
                    int iP12 = dtk.p(jjdVarF2, "display_name");
                    int iP13 = dtk.p(jjdVarF2, "avatar_url");
                    int iP14 = dtk.p(jjdVarF2, "is_vip");
                    int iP15 = dtk.p(jjdVarF2, "relationship_at");
                    int iP16 = dtk.p(jjdVarF2, "cached_at");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF2.Z()) {
                        arrayList2.add(new x0g(w0g.b(jjdVarF2.L(iP9)), jjdVarF2.L(iP10), jjdVarF2.L(iP11), jjdVarF2.isNull(iP12) ? null : jjdVarF2.L(iP12), jjdVarF2.isNull(iP13) ? null : jjdVarF2.L(iP13), ((int) jjdVarF2.getLong(iP14)) != 0, jjdVarF2.L(iP15), jjdVarF2.getLong(iP16)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF2.close();
                }
            case 3:
                d26.N(obj);
                jjd jjdVarF3 = bjdVar.f0("SELECT * FROM social_relationships WHERE relationship_type = 'FOLLOWING' ORDER BY relationship_at DESC");
                try {
                    int iP17 = dtk.p(jjdVarF3, "relationship_type");
                    int iP18 = dtk.p(jjdVarF3, "user_slug");
                    int iP19 = dtk.p(jjdVarF3, "username");
                    int iP20 = dtk.p(jjdVarF3, "display_name");
                    int iP21 = dtk.p(jjdVarF3, "avatar_url");
                    int iP22 = dtk.p(jjdVarF3, "is_vip");
                    int iP23 = dtk.p(jjdVarF3, "relationship_at");
                    int iP24 = dtk.p(jjdVarF3, "cached_at");
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF3.Z()) {
                        arrayList3.add(new x0g(w0g.b(jjdVarF3.L(iP17)), jjdVarF3.L(iP18), jjdVarF3.L(iP19), jjdVarF3.isNull(iP20) ? null : jjdVarF3.L(iP20), jjdVarF3.isNull(iP21) ? null : jjdVarF3.L(iP21), ((int) jjdVarF3.getLong(iP22)) != 0, jjdVarF3.L(iP23), jjdVarF3.getLong(iP24)));
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF3.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF4 = bjdVar.f0("\n        SELECT f.* FROM social_relationships f\n        WHERE f.relationship_type = 'FOLLOWING'\n        AND f.user_slug IN (\n            SELECT user_slug FROM social_relationships WHERE relationship_type = 'FOLLOWER'\n        )\n        ORDER BY f.relationship_at DESC\n    ");
                try {
                    int iP25 = dtk.p(jjdVarF4, "relationship_type");
                    int iP26 = dtk.p(jjdVarF4, "user_slug");
                    int iP27 = dtk.p(jjdVarF4, "username");
                    int iP28 = dtk.p(jjdVarF4, "display_name");
                    int iP29 = dtk.p(jjdVarF4, "avatar_url");
                    int iP30 = dtk.p(jjdVarF4, "is_vip");
                    int iP31 = dtk.p(jjdVarF4, "relationship_at");
                    int iP32 = dtk.p(jjdVarF4, "cached_at");
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF4.Z()) {
                        arrayList4.add(new x0g(w0g.b(jjdVarF4.L(iP25)), jjdVarF4.L(iP26), jjdVarF4.L(iP27), jjdVarF4.isNull(iP28) ? null : jjdVarF4.L(iP28), jjdVarF4.isNull(iP29) ? null : jjdVarF4.L(iP29), ((int) jjdVarF4.getLong(iP30)) != 0, jjdVarF4.L(iP31), jjdVarF4.getLong(iP32)));
                        break;
                    }
                    return arrayList4;
                } finally {
                    jjdVarF4.close();
                }
        }
    }
}
