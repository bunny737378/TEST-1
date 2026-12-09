package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zmi implements l3d {
    public static final List d = bn1.O("app", "localizations", "variable_config", "custom_variables");
    public final g4d a;
    public final hc3 b;
    public final tv5 c;

    public zmi(g4d g4dVar) {
        ufg ufgVarQ = jn4.q();
        ay3 ay3Var = xc4.a;
        da3 da3VarA = bv3.a(i53.G(ufgVarQ, gx3.u));
        this.a = g4dVar;
        this.b = da3VarA;
        this.c = new tv5();
    }

    @Override // defpackage.l3d
    public final void a(int i) {
        i53.A(this.b, null, null, new fl0(this, i, null, (byte) 15), 3);
    }

    @Override // defpackage.l3d
    public final void b(int i) {
        this.c.a(i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object c(la3 la3Var) {
        umi umiVar;
        bni bniVar = bni.c;
        if (la3Var instanceof umi) {
            umiVar = (umi) la3Var;
            int i = umiVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                umiVar.x = i - Integer.MIN_VALUE;
            } else {
                umiVar = new umi(this, la3Var);
            }
        } else {
            umiVar = new umi(this, la3Var);
        }
        Object objE = umiVar.v;
        int i2 = umiVar.x;
        if (i2 == 0) {
            d26.N(objE);
            g4d g4dVar = this.a;
            if (!g4dVar.l) {
                Log.e("[Purchases] - ERROR", "ui_config is unavailable: remote config is disabled for this SDK configuration.");
                return bniVar;
            }
            l4d l4dVar = l4d.UiConfig;
            umiVar.x = 1;
            objE = g4dVar.e(l4dVar, umiVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objE);
        }
        j33 j33Var = (j33) objE;
        ArrayList arrayList = new ArrayList();
        List list = d;
        for (Object obj : list) {
            String str = (String) obj;
            if (j33Var != null && j33Var.containsKey(str)) {
                arrayList.add(obj);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        se8 se8Var = se8.VERBOSE;
        if (zIsEmpty) {
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "The ui_config topic " + (j33Var == null ? "is absent" : "carries no ui_config part") + "; nothing to resolve.");
            }
            return bni.a;
        }
        if (m23.a.compareTo(se8Var) <= 0) {
            Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "The ui_config topic carries " + arrayList.size() + " of " + list.size() + " part(s) " + arrayList + ", but they could not be resolved into a UiConfig.");
        }
        return bniVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ja3 ja3Var) {
        vmi vmiVar;
        if (ja3Var instanceof vmi) {
            vmiVar = (vmi) ja3Var;
            int i = vmiVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                vmiVar.x = i - Integer.MIN_VALUE;
            } else {
                vmiVar = new vmi(this, ja3Var);
            }
        } else {
            vmiVar = new vmi(this, ja3Var);
        }
        Object objF = vmiVar.v;
        int i2 = vmiVar.x;
        if (i2 == 0) {
            d26.N(objF);
            vmiVar.x = 1;
            objF = f(vmiVar);
            Object obj = jc3.q;
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objF);
        }
        ani aniVar = objF instanceof ani ? (ani) objF : null;
        if (aniVar != null) {
            return aniVar.a();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[LOOP:0: B:43:0x009d->B:54:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008b, code lost:
    
        if (r10 != r8) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.la3 r10) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zmi.e(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(ja3 ja3Var) {
        xmi xmiVar;
        if (ja3Var instanceof xmi) {
            xmiVar = (xmi) ja3Var;
            int i = xmiVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                xmiVar.x = i - Integer.MIN_VALUE;
            } else {
                xmiVar = new xmi(this, ja3Var);
            }
        } else {
            xmiVar = new xmi(this, ja3Var);
        }
        Object objZ = xmiVar.v;
        jc3 jc3Var = jc3.q;
        int i2 = xmiVar.x;
        if (i2 == 0) {
            d26.N(objZ);
            tmi tmiVar = (tmi) this.c.b;
            if (tmiVar != null) {
                return new ani(tmiVar);
            }
            g4d g4dVar = this.a;
            u3i u3iVar = new u3i((byte) 26);
            oye oyeVar = new oye(this, null);
            xmiVar.x = 1;
            objZ = n7b.Z(g4dVar, u3iVar, oyeVar, xmiVar);
            if (objZ == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objZ);
        }
        cni cniVar = (cni) objZ;
        return cniVar == null ? bni.b : cniVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(int i, la3 la3Var) {
        ymi ymiVar;
        int i2;
        tmi tmiVar;
        if (la3Var instanceof ymi) {
            ymiVar = (ymi) la3Var;
            int i3 = ymiVar.y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ymiVar.y = i3 - Integer.MIN_VALUE;
            } else {
                ymiVar = new ymi(this, la3Var);
            }
        } else {
            ymiVar = new ymi(this, la3Var);
        }
        Object objE = ymiVar.w;
        int i4 = ymiVar.y;
        tv5 tv5Var = this.c;
        woi woiVar = woi.a;
        Object obj = jc3.q;
        if (i4 == 0) {
            d26.N(objE);
            if (!tv5Var.b(i)) {
                l4d l4dVar = l4d.UiConfig;
                ymiVar.v = i;
                ymiVar.y = 1;
                objE = this.a.e(l4dVar, ymiVar);
                if (objE != obj) {
                }
                return obj;
            }
            return woiVar;
        }
        if (i4 == 1) {
            i = ymiVar.v;
            d26.N(objE);
        } else {
            if (i4 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = ymiVar.v;
            d26.N(objE);
        }
        tmiVar = (tmi) objE;
        if (tmiVar == null) {
            tv5Var.a(i2);
            return woiVar;
        }
        tv5Var.c(i2, tmiVar);
        return woiVar;
        if (objE != null) {
            ymiVar.v = i;
            ymiVar.y = 2;
            objE = e(ymiVar);
            if (objE != obj) {
                i2 = i;
                tmiVar = (tmi) objE;
                if (tmiVar == null) {
                    tv5Var.a(i2);
                    return woiVar;
                }
                tv5Var.c(i2, tmiVar);
                return woiVar;
            }
            return obj;
        }
        return woiVar;
    }

    public final void h(int i) {
        i53.A(this.b, null, null, new hl0(this, i, null, (byte) 5), 3);
    }
}
