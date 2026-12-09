package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class dek {
    public final mfk a;
    public final zmi b;
    public final hc3 c;
    public final boolean d;
    public final Object e;
    public volatile az3 f;

    public dek(mfk mfkVar, zmi zmiVar, zdk zdkVar, boolean z) {
        ufg ufgVarQ = jn4.q();
        ay3 ay3Var = xc4.a;
        da3 da3VarA = bv3.a(i53.G(ufgVarQ, gx3.u));
        this.a = mfkVar;
        this.b = zmiVar;
        this.c = da3VarA;
        this.d = z;
        this.e = new Object();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(String str, gt5 gt5Var, la3 la3Var) {
        aek aekVar;
        if (la3Var instanceof aek) {
            aekVar = (aek) la3Var;
            int i = aekVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                aekVar.y = i - Integer.MIN_VALUE;
            } else {
                aekVar = new aek(this, la3Var);
            }
        } else {
            aekVar = new aek(this, la3Var);
        }
        Object obj = aekVar.w;
        int i2 = aekVar.y;
        try {
            if (i2 == 0) {
                d26.N(obj);
                aekVar.v = str;
                aekVar.y = 1;
                Object objJ = gt5Var.j(aekVar);
                jc3 jc3Var = jc3.q;
                str = jc3Var;
                if (objJ == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                String str2 = aekVar.v;
                d26.N(obj);
                str = str2;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.e("[Purchases] - ERROR", "Failed to ready " + str + " before getOfferings; proceeding without it.", e2);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(la3 la3Var) {
        cek cekVar;
        if (la3Var instanceof cek) {
            cekVar = (cek) la3Var;
            int i = cekVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                cekVar.x = i - Integer.MIN_VALUE;
            } else {
                cekVar = new cek(this, la3Var);
            }
        } else {
            cekVar = new cek(this, la3Var);
        }
        Object objF = cekVar.v;
        int i2 = cekVar.x;
        if (i2 == 0) {
            d26.N(objF);
            cekVar.x = 1;
            objF = this.b.f(cekVar);
            jc3 jc3Var = jc3.q;
            if (objF == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objF);
        }
        cni cniVar = (cni) objF;
        if (!(cniVar instanceof ani)) {
            if (e77.i(cniVar, bni.a)) {
                se8 se8Var = se8.VERBOSE;
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.v("[Purchases] - " + se8Var.name(), "Remote config has no ui_config to resolve before getOfferings.");
                }
            } else if (e77.i(cniVar, bni.b)) {
                se8 se8Var2 = se8.VERBOSE;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.v("[Purchases] - " + se8Var2.name(), "ui_config was superseded by a newer config commit before getOfferings; the next read re-resolves it.");
                }
            } else {
                if (!e77.i(cniVar, bni.c)) {
                    qp3.c();
                    return null;
                }
                Log.e("[Purchases] - ERROR", "Failed to ready ui_config before getOfferings; proceeding without it.");
            }
        }
        return woi.a;
    }
}
