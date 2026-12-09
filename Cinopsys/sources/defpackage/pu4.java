package defpackage;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class pu4 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pu4(String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object z(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT * FROM local_lists WHERE local_id = ?");
        try {
            jjdVarF0.A(1, this.y);
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "local_id");
            int iP3 = dtk.p(jjdVarF0, "backend_id");
            int iP4 = dtk.p(jjdVarF0, "slug");
            int iP5 = dtk.p(jjdVarF0, "name");
            int iP6 = dtk.p(jjdVarF0, "description");
            int iP7 = dtk.p(jjdVarF0, "privacy");
            int iP8 = dtk.p(jjdVarF0, "display_numbers");
            int iP9 = dtk.p(jjdVarF0, "allow_comments");
            int iP10 = dtk.p(jjdVarF0, "sort_by");
            int iP11 = dtk.p(jjdVarF0, "sort_how");
            int iP12 = dtk.p(jjdVarF0, "share_link");
            int iP13 = dtk.p(jjdVarF0, "item_count");
            int iP14 = dtk.p(jjdVarF0, "created_at");
            int iP15 = dtk.p(jjdVarF0, "updated_at");
            int iP16 = dtk.p(jjdVarF0, "is_dynamic");
            int iP17 = dtk.p(jjdVarF0, "has_local_order");
            int iP18 = dtk.p(jjdVarF0, "list_type");
            int iP19 = dtk.p(jjdVarF0, "media_type");
            int iP20 = dtk.p(jjdVarF0, "show_progress");
            Object za8Var = null;
            if (jjdVarF0.Z()) {
                za8Var = new za8(jjdVarF0.getLong(iP), jjdVarF0.L(iP2), jjdVarF0.isNull(iP3) ? null : jjdVarF0.L(iP3), jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4), jjdVarF0.L(iP5), jjdVarF0.isNull(iP6) ? null : jjdVarF0.L(iP6), jjdVarF0.L(iP7), ((int) jjdVarF0.getLong(iP8)) != 0, ((int) jjdVarF0.getLong(iP9)) != 0, jjdVarF0.L(iP10), jjdVarF0.L(iP11), jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12), (int) jjdVarF0.getLong(iP13), jjdVarF0.L(iP14), jjdVarF0.L(iP15), ((int) jjdVarF0.getLong(iP16)) != 0, ((int) jjdVarF0.getLong(iP17)) != 0, jjdVarF0.isNull(iP18) ? null : jjdVarF0.L(iP18), jjdVarF0.isNull(iP19) ? null : jjdVarF0.L(iP19), ((int) jjdVarF0.getLong(iP20)) != 0);
            }
            return za8Var;
        } finally {
            jjdVarF0.close();
        }
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((pu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 1:
                ((pu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 2:
                ((pu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 3:
                return ((pu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 4:
                ((pu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 5:
                return ((pu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 6:
                return ((pu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 7:
                ((pu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 8:
                ((pu4) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 9:
                ((pu4) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 10:
                ((pu4) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 11:
                ((pu4) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 12:
                ((pu4) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((pu4) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 14:
                ((pu4) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 15:
                ((pu4) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 16:
                ((pu4) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 17:
                ((pu4) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 18:
                ((pu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 19:
                return ((pu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 20:
                return ((pu4) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 21:
                ((pu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 22:
                return ((pu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 23:
                return ((pu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 24:
                return ((pu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 25:
                return ((pu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 26:
                ((pu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 27:
                return ((pu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 28:
                ((pu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            default:
                return ((pu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                pu4 pu4Var = new pu4(this.y, ja3Var, (byte) 0);
                pu4Var.x = obj;
                return pu4Var;
            case 1:
                pu4 pu4Var2 = new pu4(this.y, ja3Var, (byte) 1);
                pu4Var2.x = obj;
                return pu4Var2;
            case 2:
                pu4 pu4Var3 = new pu4(this.y, ja3Var, (byte) 2);
                pu4Var3.x = obj;
                return pu4Var3;
            case 3:
                pu4 pu4Var4 = new pu4(this.y, ja3Var, (byte) 3);
                pu4Var4.x = obj;
                return pu4Var4;
            case 4:
                pu4 pu4Var5 = new pu4(this.y, ja3Var, (byte) 4);
                pu4Var5.x = obj;
                return pu4Var5;
            case 5:
                pu4 pu4Var6 = new pu4(this.y, ja3Var, (byte) 5);
                pu4Var6.x = obj;
                return pu4Var6;
            case 6:
                pu4 pu4Var7 = new pu4(this.y, ja3Var, (byte) 6);
                pu4Var7.x = obj;
                return pu4Var7;
            case 7:
                pu4 pu4Var8 = new pu4(this.y, ja3Var, (byte) 7);
                pu4Var8.x = obj;
                return pu4Var8;
            case 8:
                pu4 pu4Var9 = new pu4(this.y, ja3Var, (byte) 8);
                pu4Var9.x = obj;
                return pu4Var9;
            case 9:
                pu4 pu4Var10 = new pu4(this.y, ja3Var, (byte) 9);
                pu4Var10.x = obj;
                return pu4Var10;
            case 10:
                pu4 pu4Var11 = new pu4(this.y, ja3Var, (byte) 10);
                pu4Var11.x = obj;
                return pu4Var11;
            case 11:
                pu4 pu4Var12 = new pu4(this.y, ja3Var, (byte) 11);
                pu4Var12.x = obj;
                return pu4Var12;
            case 12:
                pu4 pu4Var13 = new pu4(this.y, ja3Var, (byte) 12);
                pu4Var13.x = obj;
                return pu4Var13;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                pu4 pu4Var14 = new pu4(this.y, ja3Var, (byte) 13);
                pu4Var14.x = obj;
                return pu4Var14;
            case 14:
                pu4 pu4Var15 = new pu4(this.y, ja3Var, (byte) 14);
                pu4Var15.x = obj;
                return pu4Var15;
            case 15:
                pu4 pu4Var16 = new pu4(this.y, ja3Var, (byte) 15);
                pu4Var16.x = obj;
                return pu4Var16;
            case 16:
                pu4 pu4Var17 = new pu4(this.y, ja3Var, (byte) 16);
                pu4Var17.x = obj;
                return pu4Var17;
            case 17:
                pu4 pu4Var18 = new pu4(this.y, ja3Var, (byte) 17);
                pu4Var18.x = obj;
                return pu4Var18;
            case 18:
                pu4 pu4Var19 = new pu4(this.y, ja3Var, (byte) 18);
                pu4Var19.x = obj;
                return pu4Var19;
            case 19:
                pu4 pu4Var20 = new pu4(this.y, ja3Var, (byte) 19);
                pu4Var20.x = obj;
                return pu4Var20;
            case 20:
                pu4 pu4Var21 = new pu4(this.y, ja3Var, (byte) 20);
                pu4Var21.x = obj;
                return pu4Var21;
            case 21:
                pu4 pu4Var22 = new pu4(this.y, ja3Var, (byte) 21);
                pu4Var22.x = obj;
                return pu4Var22;
            case 22:
                pu4 pu4Var23 = new pu4(this.y, ja3Var, (byte) 22);
                pu4Var23.x = obj;
                return pu4Var23;
            case 23:
                pu4 pu4Var24 = new pu4(this.y, ja3Var, (byte) 23);
                pu4Var24.x = obj;
                return pu4Var24;
            case 24:
                pu4 pu4Var25 = new pu4(this.y, ja3Var, (byte) 24);
                pu4Var25.x = obj;
                return pu4Var25;
            case 25:
                pu4 pu4Var26 = new pu4(this.y, ja3Var, (byte) 25);
                pu4Var26.x = obj;
                return pu4Var26;
            case 26:
                pu4 pu4Var27 = new pu4(this.y, ja3Var, (byte) 26);
                pu4Var27.x = obj;
                return pu4Var27;
            case 27:
                pu4 pu4Var28 = new pu4(this.y, ja3Var, (byte) 27);
                pu4Var28.x = obj;
                return pu4Var28;
            case 28:
                pu4 pu4Var29 = new pu4(this.y, ja3Var, (byte) 28);
                pu4Var29.x = obj;
                return pu4Var29;
            default:
                pu4 pu4Var30 = new pu4(this.y, ja3Var, (byte) 29);
                pu4Var30.x = obj;
                return pu4Var30;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        boolean z;
        boolean z2;
        Object acdVar;
        byte b = this.w;
        Object l = null;
        woi woiVar = woi.a;
        String str = this.y;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("UPDATE episodes SET is_watched = ?, watched_at = ? WHERE show_backend_id = ?");
                try {
                    jjdVarF0.e(1, 0L);
                    jjdVarF0.j(2);
                    jjdVarF0.A(3, str);
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("UPDATE followed_lists SET new_items = 0 WHERE list_backend_id = ?");
                try {
                    jjdVarF1.A(1, str);
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
            case 2:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("DELETE FROM followed_lists WHERE list_backend_id = ?");
                try {
                    jjdVarF2.A(1, str);
                    jjdVarF2.Z();
                    return woiVar;
                } finally {
                    jjdVarF2.close();
                }
            case 3:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("SELECT EXISTS(SELECT 1 FROM followed_lists WHERE list_backend_id = ?)");
                try {
                    jjdVarF3.A(1, str);
                    if (jjdVarF3.Z()) {
                        z = false;
                        if (((int) jjdVarF3.getLong(0)) != 0) {
                            z2 = true;
                        }
                        jjdVarF3.close();
                        return Boolean.valueOf(z2);
                    }
                    z = false;
                    z2 = z;
                    jjdVarF3.close();
                    return Boolean.valueOf(z2);
                } catch (Throwable th) {
                    jjdVarF3.close();
                    throw th;
                }
            case 4:
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0("DELETE FROM friend_activity_items WHERE owner_slug = ?");
                try {
                    jjdVarF4.A(1, str);
                    jjdVarF4.Z();
                    return woiVar;
                } finally {
                    jjdVarF4.close();
                }
            case 5:
                bjd bjdVar6 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF5 = bjdVar6.f0("SELECT MAX(fetched_at) FROM friend_activity_items WHERE owner_slug = ?");
                try {
                    jjdVarF5.A(1, str);
                    if (jjdVarF5.Z() && !jjdVarF5.isNull(0)) {
                        l = new Long(jjdVarF5.getLong(0));
                    }
                    return l;
                } finally {
                    jjdVarF5.close();
                }
            case 6:
                bjd bjdVar7 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF6 = bjdVar7.f0("SELECT * FROM friend_activity_items WHERE owner_slug = ? ORDER BY watched_at DESC");
                try {
                    jjdVarF6.A(1, str);
                    int iP = dtk.p(jjdVarF6, "owner_slug");
                    int iP2 = dtk.p(jjdVarF6, "history_id");
                    int iP3 = dtk.p(jjdVarF6, "user_slug");
                    int iP4 = dtk.p(jjdVarF6, "username");
                    int iP5 = dtk.p(jjdVarF6, "display_name");
                    int iP6 = dtk.p(jjdVarF6, "avatar_url");
                    int iP7 = dtk.p(jjdVarF6, "is_friend");
                    int iP8 = dtk.p(jjdVarF6, "watched_at");
                    int iP9 = dtk.p(jjdVarF6, "fetched_at");
                    int iP10 = dtk.p(jjdVarF6, "payload");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF6.Z()) {
                        arrayList.add(new as5(jjdVarF6.L(iP), jjdVarF6.getLong(iP2), jjdVarF6.L(iP3), jjdVarF6.L(iP4), jjdVarF6.isNull(iP5) ? null : jjdVarF6.L(iP5), jjdVarF6.isNull(iP6) ? null : jjdVarF6.L(iP6), ((int) jjdVarF6.getLong(iP7)) != 0, jjdVarF6.L(iP8), jjdVarF6.getLong(iP9), jjdVarF6.L(iP10)));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF6.close();
                }
            case 7:
                bjd bjdVar8 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF7 = bjdVar8.f0("\n        DELETE FROM friend_activity_items\n        WHERE owner_slug = ?\n        AND history_id NOT IN (\n            SELECT history_id FROM friend_activity_items\n            WHERE owner_slug = ?\n            ORDER BY watched_at DESC\n            LIMIT ?\n        )\n        ");
                try {
                    jjdVarF7.A(1, str);
                    jjdVarF7.A(2, str);
                    jjdVarF7.e(3, 300L);
                    jjdVarF7.Z();
                    return woiVar;
                } finally {
                    jjdVarF7.close();
                }
            case 8:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                t3aVar.e(yh6.h, str);
                return woiVar;
            case 9:
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                t3aVar2.e(yh6.p, str);
                return woiVar;
            case 10:
                t3a t3aVar3 = (t3a) this.x;
                d26.N(obj);
                t3aVar3.e(yh6.o, str);
                return woiVar;
            case 11:
                t3a t3aVar4 = (t3a) this.x;
                d26.N(obj);
                t3aVar4.e(yh6.m, str);
                return woiVar;
            case 12:
                t3a t3aVar5 = (t3a) this.x;
                d26.N(obj);
                t3aVar5.e(yh6.f, str);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                t3a t3aVar6 = (t3a) this.x;
                d26.N(obj);
                t3aVar6.e(yh6.n, str);
                return woiVar;
            case 14:
                t3a t3aVar7 = (t3a) this.x;
                d26.N(obj);
                t3aVar7.e(yh6.g, str);
                return woiVar;
            case 15:
                t3a t3aVar8 = (t3a) this.x;
                d26.N(obj);
                t3aVar8.e(yh6.s, str);
                return woiVar;
            case 16:
                t3a t3aVar9 = (t3a) this.x;
                d26.N(obj);
                t3aVar9.e(yh6.q, str);
                return woiVar;
            case 17:
                t3a t3aVar10 = (t3a) this.x;
                d26.N(obj);
                t3aVar10.e(yh6.r, str);
                return woiVar;
            case 18:
                bjd bjdVar9 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF8 = bjdVar9.f0("DELETE FROM liked_lists WHERE list_backend_id = ?");
                try {
                    jjdVarF8.A(1, str);
                    jjdVarF8.Z();
                    return woiVar;
                } finally {
                    jjdVarF8.close();
                }
            case 19:
                bjd bjdVar10 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF9 = bjdVar10.f0("SELECT EXISTS(SELECT 1 FROM liked_lists WHERE list_backend_id = ?)");
                try {
                    jjdVarF9.A(1, str);
                    return Boolean.valueOf(jjdVarF9.Z() && ((int) jjdVarF9.getLong(0)) != 0);
                } finally {
                    jjdVarF9.close();
                }
            case 20:
                d26.N(obj);
                File file = new File(str);
                if (!file.isFile()) {
                    file = null;
                }
                if (file == null) {
                    return null;
                }
                try {
                    byte[] bArrK0 = yb5.k0(file);
                    String name = file.getName();
                    name.getClass();
                    String strS1 = xcg.s1('.', name, "");
                    if (xcg.X0(strS1)) {
                        strS1 = "png";
                    }
                    acdVar = new gt0(strS1, bArrK0);
                    break;
                } catch (Throwable th2) {
                    acdVar = new acd(th2);
                }
                if (acdVar instanceof acd) {
                    return null;
                }
                return acdVar;
            case 21:
                bjd bjdVar11 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF10 = bjdVar11.f0("DELETE FROM local_lists WHERE local_id = ?");
                try {
                    jjdVarF10.A(1, str);
                    jjdVarF10.Z();
                    return woiVar;
                } finally {
                    jjdVarF10.close();
                }
            case 22:
                bjd bjdVar12 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF11 = bjdVar12.f0("SELECT * FROM local_lists WHERE backend_id = ?");
                try {
                    jjdVarF11.A(1, str);
                    int iP11 = dtk.p(jjdVarF11, "id");
                    int iP12 = dtk.p(jjdVarF11, "local_id");
                    int iP13 = dtk.p(jjdVarF11, "backend_id");
                    int iP14 = dtk.p(jjdVarF11, "slug");
                    int iP15 = dtk.p(jjdVarF11, "name");
                    int iP16 = dtk.p(jjdVarF11, "description");
                    int iP17 = dtk.p(jjdVarF11, "privacy");
                    int iP18 = dtk.p(jjdVarF11, "display_numbers");
                    int iP19 = dtk.p(jjdVarF11, "allow_comments");
                    int iP20 = dtk.p(jjdVarF11, "sort_by");
                    int iP21 = dtk.p(jjdVarF11, "sort_how");
                    int iP22 = dtk.p(jjdVarF11, "share_link");
                    int iP23 = dtk.p(jjdVarF11, "item_count");
                    int iP24 = dtk.p(jjdVarF11, "created_at");
                    int iP25 = dtk.p(jjdVarF11, "updated_at");
                    int iP26 = dtk.p(jjdVarF11, "is_dynamic");
                    int iP27 = dtk.p(jjdVarF11, "has_local_order");
                    int iP28 = dtk.p(jjdVarF11, "list_type");
                    int iP29 = dtk.p(jjdVarF11, "media_type");
                    int iP30 = dtk.p(jjdVarF11, "show_progress");
                    if (jjdVarF11.Z()) {
                        l = new za8(jjdVarF11.getLong(iP11), jjdVarF11.L(iP12), jjdVarF11.isNull(iP13) ? null : jjdVarF11.L(iP13), jjdVarF11.isNull(iP14) ? null : jjdVarF11.L(iP14), jjdVarF11.L(iP15), jjdVarF11.isNull(iP16) ? null : jjdVarF11.L(iP16), jjdVarF11.L(iP17), ((int) jjdVarF11.getLong(iP18)) != 0, ((int) jjdVarF11.getLong(iP19)) != 0, jjdVarF11.L(iP20), jjdVarF11.L(iP21), jjdVarF11.isNull(iP22) ? null : jjdVarF11.L(iP22), (int) jjdVarF11.getLong(iP23), jjdVarF11.L(iP24), jjdVarF11.L(iP25), ((int) jjdVarF11.getLong(iP26)) != 0, ((int) jjdVarF11.getLong(iP27)) != 0, jjdVarF11.isNull(iP28) ? null : jjdVarF11.L(iP28), jjdVarF11.isNull(iP29) ? null : jjdVarF11.L(iP29), ((int) jjdVarF11.getLong(iP30)) != 0);
                    }
                    return l;
                } finally {
                    jjdVarF11.close();
                }
            case 23:
                bjd bjdVar13 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF12 = bjdVar13.f0("SELECT * FROM local_lists WHERE local_id = ?");
                try {
                    jjdVarF12.A(1, str);
                    int iP31 = dtk.p(jjdVarF12, "id");
                    int iP32 = dtk.p(jjdVarF12, "local_id");
                    int iP33 = dtk.p(jjdVarF12, "backend_id");
                    int iP34 = dtk.p(jjdVarF12, "slug");
                    int iP35 = dtk.p(jjdVarF12, "name");
                    int iP36 = dtk.p(jjdVarF12, "description");
                    int iP37 = dtk.p(jjdVarF12, "privacy");
                    int iP38 = dtk.p(jjdVarF12, "display_numbers");
                    int iP39 = dtk.p(jjdVarF12, "allow_comments");
                    int iP40 = dtk.p(jjdVarF12, "sort_by");
                    int iP41 = dtk.p(jjdVarF12, "sort_how");
                    int iP42 = dtk.p(jjdVarF12, "share_link");
                    int iP43 = dtk.p(jjdVarF12, "item_count");
                    int iP44 = dtk.p(jjdVarF12, "created_at");
                    int iP45 = dtk.p(jjdVarF12, "updated_at");
                    int iP46 = dtk.p(jjdVarF12, "is_dynamic");
                    int iP47 = dtk.p(jjdVarF12, "has_local_order");
                    int iP48 = dtk.p(jjdVarF12, "list_type");
                    int iP49 = dtk.p(jjdVarF12, "media_type");
                    int iP50 = dtk.p(jjdVarF12, "show_progress");
                    if (jjdVarF12.Z()) {
                        l = new za8(jjdVarF12.getLong(iP31), jjdVarF12.L(iP32), jjdVarF12.isNull(iP33) ? null : jjdVarF12.L(iP33), jjdVarF12.isNull(iP34) ? null : jjdVarF12.L(iP34), jjdVarF12.L(iP35), jjdVarF12.isNull(iP36) ? null : jjdVarF12.L(iP36), jjdVarF12.L(iP37), ((int) jjdVarF12.getLong(iP38)) != 0, ((int) jjdVarF12.getLong(iP39)) != 0, jjdVarF12.L(iP40), jjdVarF12.L(iP41), jjdVarF12.isNull(iP42) ? null : jjdVarF12.L(iP42), (int) jjdVarF12.getLong(iP43), jjdVarF12.L(iP44), jjdVarF12.L(iP45), ((int) jjdVarF12.getLong(iP46)) != 0, ((int) jjdVarF12.getLong(iP47)) != 0, jjdVarF12.isNull(iP48) ? null : jjdVarF12.L(iP48), jjdVarF12.isNull(iP49) ? null : jjdVarF12.L(iP49), ((int) jjdVarF12.getLong(iP50)) != 0);
                    }
                    return l;
                } finally {
                    jjdVarF12.close();
                }
            case 24:
                bjd bjdVar14 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF13 = bjdVar14.f0("SELECT * FROM local_lists WHERE backend_id IS NULL AND TRIM(name) = TRIM(?) ORDER BY created_at ASC");
                try {
                    jjdVarF13.A(1, str);
                    int iP51 = dtk.p(jjdVarF13, "id");
                    int iP52 = dtk.p(jjdVarF13, "local_id");
                    int iP53 = dtk.p(jjdVarF13, "backend_id");
                    int iP54 = dtk.p(jjdVarF13, "slug");
                    int iP55 = dtk.p(jjdVarF13, "name");
                    int iP56 = dtk.p(jjdVarF13, "description");
                    int iP57 = dtk.p(jjdVarF13, "privacy");
                    int iP58 = dtk.p(jjdVarF13, "display_numbers");
                    int iP59 = dtk.p(jjdVarF13, "allow_comments");
                    int iP60 = dtk.p(jjdVarF13, "sort_by");
                    int iP61 = dtk.p(jjdVarF13, "sort_how");
                    int iP62 = dtk.p(jjdVarF13, "share_link");
                    int iP63 = dtk.p(jjdVarF13, "item_count");
                    int iP64 = dtk.p(jjdVarF13, "created_at");
                    int iP65 = dtk.p(jjdVarF13, "updated_at");
                    int iP66 = dtk.p(jjdVarF13, "is_dynamic");
                    int iP67 = dtk.p(jjdVarF13, "has_local_order");
                    int iP68 = dtk.p(jjdVarF13, "list_type");
                    int iP69 = dtk.p(jjdVarF13, "media_type");
                    int iP70 = dtk.p(jjdVarF13, "show_progress");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF13.Z()) {
                        long j = jjdVarF13.getLong(iP51);
                        String strL = jjdVarF13.L(iP52);
                        String strL2 = jjdVarF13.isNull(iP53) ? null : jjdVarF13.L(iP53);
                        String strL3 = jjdVarF13.isNull(iP54) ? null : jjdVarF13.L(iP54);
                        String strL4 = jjdVarF13.L(iP55);
                        String strL5 = jjdVarF13.isNull(iP56) ? null : jjdVarF13.L(iP56);
                        String strL6 = jjdVarF13.L(iP57);
                        int i = iP51;
                        int i2 = iP52;
                        boolean z3 = ((int) jjdVarF13.getLong(iP58)) != 0;
                        boolean z4 = ((int) jjdVarF13.getLong(iP59)) != 0;
                        String strL7 = jjdVarF13.L(iP60);
                        String strL8 = jjdVarF13.L(iP61);
                        String strL9 = jjdVarF13.isNull(iP62) ? null : jjdVarF13.L(iP62);
                        int i3 = (int) jjdVarF13.getLong(iP63);
                        String strL10 = jjdVarF13.L(iP64);
                        int i4 = iP65;
                        String strL11 = jjdVarF13.L(i4);
                        int i5 = iP53;
                        int i6 = iP66;
                        boolean z5 = ((int) jjdVarF13.getLong(i6)) != 0;
                        int i7 = iP62;
                        int i8 = iP67;
                        int i9 = iP63;
                        int i10 = iP68;
                        int i11 = iP69;
                        int i12 = iP70;
                        arrayList2.add(new za8(j, strL, strL2, strL3, strL4, strL5, strL6, z3, z4, strL7, strL8, strL9, i3, strL10, strL11, z5, ((int) jjdVarF13.getLong(i8)) != 0, jjdVarF13.isNull(i10) ? null : jjdVarF13.L(i10), jjdVarF13.isNull(i11) ? null : jjdVarF13.L(i11), ((int) jjdVarF13.getLong(i12)) != 0));
                        iP53 = i5;
                        iP65 = i4;
                        iP66 = i6;
                        iP52 = i2;
                        iP68 = i10;
                        iP63 = i9;
                        iP67 = i8;
                        iP69 = i11;
                        iP62 = i7;
                        iP70 = i12;
                        iP51 = i;
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF13.close();
                }
            case 25:
                return z(obj);
            case 26:
                bjd bjdVar15 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF14 = bjdVar15.f0("UPDATE local_lists SET has_local_order = ? WHERE local_id = ?");
                try {
                    jjdVarF14.e(1, 1L);
                    jjdVarF14.A(2, str);
                    jjdVarF14.Z();
                    return woiVar;
                } finally {
                    jjdVarF14.close();
                }
            case 27:
                bjd bjdVar16 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF15 = bjdVar16.f0("SELECT COUNT(*) FROM local_list_items WHERE list_local_id = ?");
                try {
                    jjdVarF15.A(1, str);
                    return lra.l(jjdVarF15, jjdVarF15.Z() ? (int) jjdVarF15.getLong(0) : 0);
                } catch (Throwable th3) {
                    jjdVarF15.close();
                    throw th3;
                }
            case 28:
                bjd bjdVar17 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF16 = bjdVar17.f0("DELETE FROM local_list_items WHERE list_local_id = ?");
                try {
                    jjdVarF16.A(1, str);
                    jjdVarF16.Z();
                    return woiVar;
                } finally {
                    jjdVarF16.close();
                }
            default:
                bjd bjdVar18 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF17 = bjdVar18.f0("SELECT MAX(rank) FROM local_list_items WHERE list_local_id = ?");
                try {
                    jjdVarF17.A(1, str);
                    if (jjdVarF17.Z() && !jjdVarF17.isNull(0)) {
                        l = new Long(jjdVarF17.getLong(0));
                    }
                    return l;
                } finally {
                    jjdVarF17.close();
                }
        }
    }
}
