package defpackage;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class odi {
    public final ydi a;
    public final gui b;
    public final mmg c;
    public final ok2 d;
    public final m45 e;
    public final ya6 f;
    public final lth g;
    public final ac3 h;
    public final ef8 i;
    public volatile Integer j;

    public odi(ydi ydiVar, gui guiVar, mmg mmgVar, ok2 ok2Var, m45 m45Var, ya6 ya6Var, lth lthVar, ac3 ac3Var) {
        ydiVar.getClass();
        guiVar.getClass();
        mmgVar.getClass();
        ok2Var.getClass();
        m45Var.getClass();
        lthVar.getClass();
        ac3Var.getClass();
        this.a = ydiVar;
        this.b = guiVar;
        this.c = mmgVar;
        this.d = ok2Var;
        this.e = m45Var;
        this.f = ya6Var;
        this.g = lthVar;
        this.h = ac3Var;
        this.i = new ef8("TraktSyncRepository");
    }

    public static tui b(afi afiVar) {
        boolean z;
        boolean z2;
        boolean z3;
        g0i g0iVar;
        g0i g0iVar2;
        g0i g0iVar3;
        g0i g0iVar4;
        g0i g0iVar5;
        kzh kzhVar = afiVar.c;
        int i = 0;
        int i2 = (kzhVar == null || (g0iVar5 = kzhVar.a) == null) ? 0 : g0iVar5.a;
        int i3 = (kzhVar == null || (g0iVar4 = kzhVar.a) == null) ? 0 : g0iVar4.b;
        int i4 = (kzhVar == null || (g0iVar3 = kzhVar.b) == null) ? 0 : g0iVar3.b;
        int i5 = (kzhVar == null || (g0iVar2 = kzhVar.c) == null) ? 0 : g0iVar2.b;
        if (kzhVar != null && (g0iVar = kzhVar.d) != null) {
            i = g0iVar.b;
        }
        int i6 = i;
        e3i e3iVar = afiVar.d;
        if (e3iVar != null) {
            boolean z4 = e3iVar.a;
            boolean z5 = e3iVar.b;
            z3 = e3iVar.c;
            z2 = z5;
            z = z4;
        } else {
            z = true;
            z2 = true;
            z3 = true;
        }
        eai eaiVar = afiVar.e;
        String str = eaiVar != null ? eaiVar.a : null;
        gu3 gu3Var = gu3.a;
        return new tui(1L, i2, i3, i4, i5, i6, z, z2, z3, str, gu3.A());
    }

    public static rui c(afi afiVar) {
        String str;
        String str2;
        boolean z;
        String str3;
        Map map;
        xei xeiVar = afiVar.a;
        String str4 = xeiVar.a;
        String str5 = xeiVar.c;
        rei reiVar = xeiVar.f;
        if (reiVar != null) {
            str = reiVar.a;
            str2 = null;
        } else {
            str = null;
            str2 = null;
        }
        boolean z2 = xeiVar.b;
        String str6 = str2;
        boolean z3 = xeiVar.d;
        uei ueiVar = xeiVar.g;
        String str7 = (ueiVar == null || (map = ueiVar.a) == null) ? str6 : (String) map.get("full");
        vsh vshVar = afiVar.b;
        String str8 = vshVar != null ? vshVar.d : str6;
        String str9 = xeiVar.h;
        String str10 = str7;
        String str11 = str8;
        String str12 = xeiVar.i;
        String str13 = xeiVar.j;
        String str14 = str6;
        Integer num = xeiVar.k;
        if (vshVar != null) {
            str14 = vshVar.a;
            str3 = vshVar.b;
            z = vshVar.c;
        } else {
            z = false;
            str3 = str14;
        }
        return new rui(1L, str4, str5, str, z2, z3, str10, str11, str9, str12, str13, num, str14, str3, z, xeiVar.l);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bc A[PHI: r1 r3 r14
      0x00bc: PHI (r1v6 ybe) = (r1v5 ybe), (r1v12 ybe) binds: [B:33:0x00ba, B:17:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x00bc: PHI (r3v4 ybe) = (r3v3 ybe), (r3v8 ybe) binds: [B:33:0x00ba, B:17:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x00bc: PHI (r14v16 java.lang.Object) = (r14v14 java.lang.Object), (r14v1 java.lang.Object) binds: [B:33:0x00ba, B:17:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00da  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e4 A[PHI: r1 r3
      0x00e4: PHI (r1v8 ybe) = (r1v6 ybe), (r1v9 ybe) binds: [B:35:0x00c2, B:42:0x00e3] A[DONT_GENERATE, DONT_INLINE]
      0x00e4: PHI (r3v5 ybe) = (r3v4 ybe), (r3v6 ybe) binds: [B:35:0x00c2, B:42:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x00f6, please report this as an issue */
    public final Serializable a(la3 la3Var) {
        mdi mdiVar;
        ybe ybeVar;
        ybe ybeVar2;
        ybe ybeVar3;
        ybe ybeVar4;
        ybe ybeVarF;
        if (la3Var instanceof mdi) {
            mdiVar = (mdi) la3Var;
            int i = mdiVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                mdiVar.z = i - Integer.MIN_VALUE;
            } else {
                mdiVar = new mdi(this, la3Var);
            }
        } else {
            mdiVar = new mdi(this, la3Var);
        }
        Object objM0 = mdiVar.x;
        int i2 = mdiVar.z;
        m45 m45Var = this.e;
        ok2 ok2Var = this.d;
        byte b = 4;
        int i3 = 2;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objM0);
            ybe ybeVar5 = new ybe();
            mdiVar.v = ybeVar5;
            mdiVar.w = ybeVar5;
            mdiVar.z = 1;
            Object objM1 = leg.M0(mdiVar, new p90(i3, ja3Var, b), ok2Var.a, true, false);
            if (objM1 != jc3Var) {
                ybeVar = ybeVar5;
                objM0 = objM1;
                ybeVar2 = ybeVar;
            }
            return jc3Var;
        }
        if (i2 == 1) {
            ybeVar2 = mdiVar.w;
            ybeVar = mdiVar.v;
            d26.N(objM0);
        } else {
            if (i2 == 2) {
                ybeVar2 = mdiVar.w;
                ybeVar3 = mdiVar.v;
                d26.N(objM0);
                if (((Number) objM0).intValue() > 0) {
                    ybeVar2.add(skg.z);
                }
                mdiVar.v = ybeVar3;
                mdiVar.w = ybeVar2;
                mdiVar.z = 3;
                objM0 = leg.M0(mdiVar, new p90(i3, ja3Var, (byte) 9), m45Var.a, true, false);
                if (objM0 != jc3Var) {
                    if (((Number) objM0).intValue() <= 0) {
                        mdiVar.v = ybeVar3;
                        mdiVar.w = ybeVar2;
                        mdiVar.z = 4;
                        objM0 = leg.M0(mdiVar, new p90(i3, ja3Var, (byte) 10), m45Var.a, true, false);
                        if (objM0 != jc3Var) {
                            ybeVar4 = ybeVar3;
                        }
                    } else {
                        ybeVar2.add(skg.E);
                        ybeVar4 = ybeVar3;
                    }
                    ybeVarF = ual.f(ybeVar4);
                    if (!ybeVarF.q.isEmpty()) {
                        leg.X0(this.i.a, null, "Orphaned local rows, forcing re-pull of: " + ybeVarF, false);
                    }
                    return ybeVarF;
                }
                return jc3Var;
            }
            if (i2 == 3) {
                ybeVar2 = mdiVar.w;
                ybeVar3 = mdiVar.v;
                d26.N(objM0);
                if (((Number) objM0).intValue() <= 0) {
                    mdiVar.v = ybeVar3;
                    mdiVar.w = ybeVar2;
                    mdiVar.z = 4;
                    objM0 = leg.M0(mdiVar, new p90(i3, ja3Var, (byte) 10), m45Var.a, true, false);
                    if (objM0 != jc3Var) {
                        ybeVar4 = ybeVar3;
                    }
                    return jc3Var;
                }
                ybeVar2.add(skg.E);
                ybeVar4 = ybeVar3;
                ybeVarF = ual.f(ybeVar4);
                if (!ybeVarF.q.isEmpty()) {
                    leg.X0(this.i.a, null, "Orphaned local rows, forcing re-pull of: " + ybeVarF, false);
                }
                return ybeVarF;
            }
            if (i2 != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ybeVar2 = mdiVar.w;
            ybeVar4 = mdiVar.v;
            d26.N(objM0);
        }
        if (((Number) objM0).intValue() > 0) {
            ybeVar3 = ybeVar4;
            ybeVar2.add(skg.E);
            ybeVar4 = ybeVar3;
        }
        ybeVarF = ual.f(ybeVar4);
        if (!ybeVarF.q.isEmpty()) {
            leg.X0(this.i.a, null, "Orphaned local rows, forcing re-pull of: " + ybeVarF, false);
        }
        return ybeVarF;
        if (((Number) objM0).intValue() > 0) {
            ybeVar2.add(skg.t);
        }
        mdiVar.v = ybeVar;
        mdiVar.w = ybeVar2;
        mdiVar.z = 2;
        objM0 = leg.M0(mdiVar, new p90(i3, ja3Var, (byte) 5), ok2Var.a, true, false);
        if (objM0 != jc3Var) {
            ybeVar3 = ybeVar;
            if (((Number) objM0).intValue() > 0) {
                ybeVar2.add(skg.z);
            }
            mdiVar.v = ybeVar3;
            mdiVar.w = ybeVar2;
            mdiVar.z = 3;
            objM0 = leg.M0(mdiVar, new p90(i3, ja3Var, (byte) 9), m45Var.a, true, false);
            if (objM0 != jc3Var) {
                if (((Number) objM0).intValue() <= 0) {
                    mdiVar.v = ybeVar3;
                    mdiVar.w = ybeVar2;
                    mdiVar.z = 4;
                    objM0 = leg.M0(mdiVar, new p90(i3, ja3Var, (byte) 10), m45Var.a, true, false);
                    if (objM0 != jc3Var) {
                        ybeVar4 = ybeVar3;
                        if (((Number) objM0).intValue() > 0) {
                            ybeVar3 = ybeVar4;
                            ybeVar2.add(skg.E);
                            ybeVar4 = ybeVar3;
                        }
                    }
                } else {
                    ybeVar2.add(skg.E);
                    ybeVar4 = ybeVar3;
                }
                ybeVarF = ual.f(ybeVar4);
                if (!ybeVarF.q.isEmpty()) {
                    leg.X0(this.i.a, null, "Orphaned local rows, forcing re-pull of: " + ybeVarF, false);
                }
                return ybeVarF;
            }
        }
        return jc3Var;
    }

    public final Object d(skg skgVar, String str, ja3 ja3Var) {
        Object objT = i53.T(this.h, new ttg(this, skgVar, str, null, (byte) 7), ja3Var);
        return objT == jc3.q ? objT : woi.a;
    }
}
