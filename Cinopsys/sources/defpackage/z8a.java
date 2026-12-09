package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.view.ViewStructure;
import com.google.firebase.perf.metrics.Trace;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class z8a implements e05, nd0, je, zoa, c3d {
    public final /* synthetic */ byte q;
    public Object t;

    public z8a(byte b) {
        this.q = b;
        switch (b) {
            case 17:
                this.t = new nfl();
                break;
            case 19:
                this.t = new HashMap();
                break;
        }
    }

    @Override // defpackage.e05
    public final vyc a() throws Throwable {
        IOException iOException = null;
        while (!((hzc) this.t).k.J) {
            try {
                ohd ohdVarB = ((hzc) this.t).b();
                if (!ohdVarB.c()) {
                    nhd nhdVarD = ohdVarB.d();
                    if (nhdVarD.b == null && nhdVarD.c == null) {
                        nhdVarD = ohdVarB.g();
                    }
                    o43 o43Var = nhdVarD.b;
                    Throwable th = nhdVarD.c;
                    if (th != null) {
                        throw th;
                    }
                    if (o43Var != null) {
                        ((hzc) this.t).p.addFirst(o43Var);
                    }
                }
                return ohdVarB.b();
            } catch (IOException e) {
                if (iOException == null) {
                    iOException = e;
                } else {
                    gq4.G(iOException, e);
                }
                if (e instanceof ql4) {
                    throw iOException;
                }
                if (!((hzc) this.t).a(null)) {
                    throw iOException;
                }
            }
        }
        w46.k("Canceled");
        return null;
    }

    @Override // defpackage.c3d
    public final void accept(Object obj, Object obj2) {
        switch (this.q) {
            case 20:
                bal balVar = (bal) ((cal) obj).u();
                t9l t9lVar = new t9l((y9l) this.t, (jyg) obj2);
                Parcel parcelG = balVar.g();
                stk.c(parcelG, t9lVar);
                balVar.H(parcelG, 27);
                break;
            default:
                jfl jflVar = new jfl((jyg) obj2, (byte) 0);
                d0l d0lVar = (d0l) ((azk) obj).u();
                lag lagVar = (lag) this.t;
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken("com.google.android.gms.auth.blockstore.internal.IBlockstoreService");
                int i = kuk.a;
                parcelObtain.writeStrongBinder(jflVar);
                parcelObtain.writeInt(1);
                lagVar.writeToParcel(parcelObtain, 0);
                d0lVar.a(parcelObtain, 10);
                break;
        }
    }

    @Override // defpackage.nd0
    public final Object b(hqd hqdVar, Float f, Float f2, jyf jyfVar, myf myfVar) {
        float fFloatValue = f.floatValue();
        float fFloatValue2 = f2.floatValue();
        Object objH = bv3.h(hqdVar, Math.signum(fFloatValue2) * Math.abs(fFloatValue), fFloatValue, leg.G(0.0f, fFloatValue2, 28), (id5) this.t, jyfVar, myfVar);
        return objH == jc3.q ? objH : (y20) objH;
    }

    @Override // defpackage.e05
    public final hzc c() {
        return (hzc) this.t;
    }

    @Override // defpackage.zoa
    public final void d(Object obj) {
        ((jyg) ((z8a) this.t).t).a.o();
    }

    public final void e() {
        ((bc4) this.t).d(false);
    }

    public final arh f() {
        List listUnmodifiableList;
        xqh xqhVarH = arh.H();
        xqhVarH.p(((Trace) this.t).v);
        xqhVarH.n(((Trace) this.t).C.q);
        Trace trace = (Trace) this.t;
        xqhVarH.o(trace.C.c(trace.D));
        for (hd3 hd3Var : ((Trace) this.t).w.values()) {
            xqhVarH.m(hd3Var.q, hd3Var.t.get());
        }
        ArrayList arrayList = ((Trace) this.t).z;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xqhVarH.l(new z8a((Trace) obj, (byte) 10).f());
            }
        }
        Map<String, String> attributes = ((Trace) this.t).getAttributes();
        xqhVarH.j();
        ((arh) xqhVarH.t).G().putAll(attributes);
        Trace trace2 = (Trace) this.t;
        synchronized (trace2.y) {
            ArrayList arrayList2 = new ArrayList();
            for (sbb sbbVar : trace2.y) {
                if (sbbVar != null) {
                    arrayList2.add(sbbVar);
                }
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList2);
        }
        rbb[] rbbVarArrB = sbb.b(listUnmodifiableList);
        if (rbbVarArrB != null) {
            List listAsList = Arrays.asList(rbbVarArrB);
            xqhVarH.j();
            ((arh) xqhVarH.t).r(listAsList);
        }
        return (arh) xqhVarH.h();
    }

    public final wyc g() {
        gc4 gc4VarI;
        bc4 bc4Var = (bc4) this.t;
        lc4 lc4Var = (lc4) bc4Var.d;
        synchronized (lc4Var.z) {
            bc4Var.d(true);
            gc4VarI = lc4Var.i(((ec4) bc4Var.c).a);
        }
        if (gc4VarI != null) {
            return new wyc(gc4VarI);
        }
        return null;
    }

    public final p6b h() {
        return ((bc4) this.t).f(1);
    }

    public final Bundle i() {
        return ((ViewStructure) this.t).getExtras();
    }

    public final int j() {
        switch (this.q) {
            case 4:
                return ((c4b) ((ml7) this.t).c.b).h();
            default:
                return ((c4b) ((do7) this.t).d.b).h();
        }
    }

    public final vmb k() {
        switch (this.q) {
            case 4:
                return new vmb((Object) ((ml7) this.t).h(), (byte) 4);
            default:
                return new vmb((Object) ((do7) this.t).h(), (byte) 5);
        }
    }

    public final p6b l() {
        return ((bc4) this.t).f(0);
    }

    public final void m(z8a z8aVar) {
        ((nfl) this.t).d(lyg.a, new z8a(this, z8aVar, (byte) 16));
    }

    public final void n() {
        ((xhk) this.t).r.E.post(new m70((Object) this, (byte) 10));
    }

    public final void o(String str) {
        ((ViewStructure) this.t).setClassName(str);
    }

    public final void p(String str) {
        ((ViewStructure) this.t).setContentDescription(str);
    }

    public final void q(int i, int i2, int i3, int i4) {
        ((ViewStructure) this.t).setDimens(i, i2, 0, 0, i3, i4);
    }

    public final void r(int i, String str) {
        ((ViewStructure) this.t).setId(i, null, null, str);
    }

    public final void s(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            ds.i("Product list cannot be empty.");
            return;
        }
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qlc qlcVar = (qlc) obj;
            if (!"play_pass_subs".equals(qlcVar.b)) {
                hashSet.add(qlcVar.b);
            }
        }
        if (hashSet.size() <= 1) {
            this.t = quk.o(arrayList);
        } else {
            ds.i("All products should be of the same product type.");
        }
    }

    public final void t(CharSequence charSequence) {
        ((ViewStructure) this.t).setText(charSequence);
    }

    public final void u(float f) {
        ((ViewStructure) this.t).setTextStyle(f, 0, 0, 0);
    }

    public final ViewStructure v() {
        return (ViewStructure) this.t;
    }

    public final void w(int i, String str, List list, boolean z, boolean z2) {
        h2l h2lVar;
        f4l f4lVar = (f4l) ((c4l) this.t).q;
        int i2 = i - 1;
        if (i2 == 0) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            h2lVar = k2lVar.E;
        } else if (i2 != 1) {
            if (i2 == 3) {
                k2l k2lVar2 = f4lVar.x;
                f4l.m(k2lVar2);
                h2lVar = k2lVar2.F;
            } else if (i2 != 4) {
                k2l k2lVar3 = f4lVar.x;
                f4l.m(k2lVar3);
                h2lVar = k2lVar3.D;
            } else if (z) {
                k2l k2lVar4 = f4lVar.x;
                f4l.m(k2lVar4);
                h2lVar = k2lVar4.B;
            } else if (z2) {
                k2l k2lVar5 = f4lVar.x;
                f4l.m(k2lVar5);
                h2lVar = k2lVar5.A;
            } else {
                k2l k2lVar6 = f4lVar.x;
                f4l.m(k2lVar6);
                h2lVar = k2lVar6.C;
            }
        } else if (z) {
            k2l k2lVar7 = f4lVar.x;
            f4l.m(k2lVar7);
            h2lVar = k2lVar7.y;
        } else if (z2) {
            k2l k2lVar8 = f4lVar.x;
            f4l.m(k2lVar8);
            h2lVar = k2lVar8.x;
        } else {
            k2l k2lVar9 = f4lVar.x;
            f4l.m(k2lVar9);
            h2lVar = k2lVar9.z;
        }
        int size = list.size();
        if (size == 1) {
            h2lVar.b(str, list.get(0));
            return;
        }
        if (size == 2) {
            h2lVar.c(list.get(0), list.get(1), str);
        } else if (size != 3) {
            h2lVar.a(str);
        } else {
            h2lVar.d(str, list.get(0), list.get(1), list.get(2));
        }
    }

    public /* synthetic */ z8a(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj2;
    }

    public /* synthetic */ z8a(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }
}
