package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.cinopsys.movieshows.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class wq5 {
    public zg A;
    public zg B;
    public ArrayDeque C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public ArrayList I;
    public ArrayList J;
    public ArrayList K;
    public yq5 L;
    public final dt M;
    public boolean b;
    public ArrayList d;
    public ArrayList e;
    public goa g;
    public final pe8 l;
    public final CopyOnWriteArrayList m;
    public final pq5 n;
    public final pq5 o;
    public final pq5 p;
    public final pq5 q;
    public final qq5 r;
    public int s;
    public kq5 t;
    public ayc u;
    public iq5 v;
    public iq5 w;
    public final rq5 x;
    public final hi2 y;
    public zg z;
    public final ArrayList a = new ArrayList();
    public final gy0 c = new gy0((byte) 9);
    public final nq5 f = new nq5(this);
    public final vu0 h = new vu0(this, 1);
    public final AtomicInteger i = new AtomicInteger();
    public final Map j = Collections.synchronizedMap(new HashMap());
    public final Map k = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v12, types: [pq5] */
    /* JADX WARN: Type inference failed for: r0v13, types: [pq5] */
    /* JADX WARN: Type inference failed for: r0v14, types: [pq5] */
    /* JADX WARN: Type inference failed for: r0v15, types: [pq5] */
    public wq5() {
        Collections.synchronizedMap(new HashMap());
        pe8 pe8Var = new pe8();
        pe8Var.q = new CopyOnWriteArrayList();
        pe8Var.t = this;
        this.l = pe8Var;
        this.m = new CopyOnWriteArrayList();
        final byte b = 0;
        this.n = new r63(this) { // from class: pq5
            public final /* synthetic */ wq5 b;

            {
                this.b = this;
            }

            @Override // defpackage.r63
            public final void accept(Object obj) {
                byte b2 = b;
                wq5 wq5Var = this.b;
                switch (b2) {
                    case 0:
                        if (wq5Var.H()) {
                            wq5Var.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (wq5Var.H() && num.intValue() == 80) {
                            wq5Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        g2a g2aVar = (g2a) obj;
                        if (wq5Var.H()) {
                            g2aVar.getClass();
                            wq5Var.m(false);
                        }
                        break;
                    default:
                        xhb xhbVar = (xhb) obj;
                        if (wq5Var.H()) {
                            xhbVar.getClass();
                            wq5Var.r(false);
                        }
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.o = new r63(this) { // from class: pq5
            public final /* synthetic */ wq5 b;

            {
                this.b = this;
            }

            @Override // defpackage.r63
            public final void accept(Object obj) {
                byte b3 = b2;
                wq5 wq5Var = this.b;
                switch (b3) {
                    case 0:
                        if (wq5Var.H()) {
                            wq5Var.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (wq5Var.H() && num.intValue() == 80) {
                            wq5Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        g2a g2aVar = (g2a) obj;
                        if (wq5Var.H()) {
                            g2aVar.getClass();
                            wq5Var.m(false);
                        }
                        break;
                    default:
                        xhb xhbVar = (xhb) obj;
                        if (wq5Var.H()) {
                            xhbVar.getClass();
                            wq5Var.r(false);
                        }
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.p = new r63(this) { // from class: pq5
            public final /* synthetic */ wq5 b;

            {
                this.b = this;
            }

            @Override // defpackage.r63
            public final void accept(Object obj) {
                byte b4 = b3;
                wq5 wq5Var = this.b;
                switch (b4) {
                    case 0:
                        if (wq5Var.H()) {
                            wq5Var.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (wq5Var.H() && num.intValue() == 80) {
                            wq5Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        g2a g2aVar = (g2a) obj;
                        if (wq5Var.H()) {
                            g2aVar.getClass();
                            wq5Var.m(false);
                        }
                        break;
                    default:
                        xhb xhbVar = (xhb) obj;
                        if (wq5Var.H()) {
                            xhbVar.getClass();
                            wq5Var.r(false);
                        }
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.q = new r63(this) { // from class: pq5
            public final /* synthetic */ wq5 b;

            {
                this.b = this;
            }

            @Override // defpackage.r63
            public final void accept(Object obj) {
                byte b5 = b4;
                wq5 wq5Var = this.b;
                switch (b5) {
                    case 0:
                        if (wq5Var.H()) {
                            wq5Var.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (wq5Var.H() && num.intValue() == 80) {
                            wq5Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        g2a g2aVar = (g2a) obj;
                        if (wq5Var.H()) {
                            g2aVar.getClass();
                            wq5Var.m(false);
                        }
                        break;
                    default:
                        xhb xhbVar = (xhb) obj;
                        if (wq5Var.H()) {
                            xhbVar.getClass();
                            wq5Var.r(false);
                        }
                        break;
                }
            }
        };
        this.r = new qq5(this);
        this.s = -1;
        this.x = new rq5(this);
        this.y = new hi2((byte) 12);
        this.C = new ArrayDeque();
        this.M = new dt(this, (byte) 3);
    }

    public static boolean F(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean G(iq5 iq5Var) {
        ArrayList arrayListU = iq5Var.L.c.u();
        int size = arrayListU.size();
        boolean zG = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayListU.get(i);
            i++;
            iq5 iq5Var2 = (iq5) obj;
            if (iq5Var2 != null) {
                zG = G(iq5Var2);
            }
            if (zG) {
                return true;
            }
        }
        return false;
    }

    public static boolean I(iq5 iq5Var) {
        if (iq5Var == null) {
            return true;
        }
        wq5 wq5Var = iq5Var.J;
        return iq5Var.equals(wq5Var.w) && I(wq5Var.v);
    }

    public static void W(iq5 iq5Var) {
        if (F(2)) {
            Log.v("FragmentManager", "show: " + iq5Var);
        }
        if (iq5Var.Q) {
            iq5Var.Q = false;
            iq5Var.Z = !iq5Var.Z;
        }
    }

    public final iq5 A(int i) {
        gy0 gy0Var = this.c;
        ArrayList arrayList = (ArrayList) gy0Var.t;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            iq5 iq5Var = (iq5) arrayList.get(size);
            if (iq5Var != null && iq5Var.N == i) {
                return iq5Var;
            }
        }
        for (cr5 cr5Var : ((HashMap) gy0Var.u).values()) {
            if (cr5Var != null) {
                iq5 iq5VarJ = cr5Var.j();
                if (iq5VarJ.N == i) {
                    return iq5VarJ;
                }
            }
        }
        return null;
    }

    public final ViewGroup B(iq5 iq5Var) {
        ViewGroup viewGroup = iq5Var.V;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (iq5Var.O <= 0 || !this.u.T()) {
            return null;
        }
        View viewR = this.u.R(iq5Var.O);
        if (viewR instanceof ViewGroup) {
            return (ViewGroup) viewR;
        }
        return null;
    }

    public final rq5 C() {
        iq5 iq5Var = this.v;
        return iq5Var != null ? iq5Var.J.C() : this.x;
    }

    public final hi2 D() {
        iq5 iq5Var = this.v;
        return iq5Var != null ? iq5Var.J.D() : this.y;
    }

    public final void E(iq5 iq5Var) {
        if (F(2)) {
            Log.v("FragmentManager", "hide: " + iq5Var);
        }
        if (iq5Var.Q) {
            return;
        }
        iq5Var.Q = true;
        iq5Var.Z = !iq5Var.Z;
        V(iq5Var);
    }

    public final boolean H() {
        iq5 iq5Var = this.v;
        if (iq5Var == null) {
            return true;
        }
        return iq5Var.y() && this.v.r().H();
    }

    public final void J(int i, boolean z) {
        kq5 kq5Var;
        if (this.t == null && i != -1) {
            ds.r("No activity");
            return;
        }
        if (z || i != this.s) {
            this.s = i;
            gy0 gy0Var = this.c;
            HashMap map = (HashMap) gy0Var.u;
            ArrayList arrayList = (ArrayList) gy0Var.t;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                cr5 cr5Var = (cr5) map.get(((iq5) obj).w);
                if (cr5Var != null) {
                    cr5Var.k();
                }
            }
            for (cr5 cr5Var2 : map.values()) {
                if (cr5Var2 != null) {
                    cr5Var2.k();
                    iq5 iq5VarJ = cr5Var2.j();
                    if (iq5VarJ.D && !iq5VarJ.A()) {
                        gy0Var.A(cr5Var2);
                    }
                }
            }
            X();
            if (this.D && (kq5Var = this.t) != null && this.s == 7) {
                kq5Var.y.invalidateOptionsMenu();
                this.D = false;
            }
        }
    }

    public final void K() {
        if (this.t != null) {
            this.E = false;
            this.F = false;
            this.L.g = false;
            for (iq5 iq5Var : this.c.w()) {
                if (iq5Var != null) {
                    iq5Var.C();
                }
            }
        }
    }

    public final boolean L() {
        y(false);
        x(true);
        iq5 iq5Var = this.w;
        if (iq5Var != null && iq5Var.l().L()) {
            return true;
        }
        boolean zM = M(this.I, this.J, -1, 0);
        if (zM) {
            this.b = true;
            try {
                O(this.I, this.J);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        Z();
        u();
        ((HashMap) this.c.u).values().removeAll(Collections.singleton(null));
        return zM;
    }

    public final boolean M(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z = (i2 & 1) != 0;
        ArrayList arrayList3 = this.d;
        int size = -1;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            if (i >= 0) {
                int size2 = this.d.size() - 1;
                while (true) {
                    if (size2 < 0) {
                        size = size2;
                        break;
                    }
                    iv0 iv0Var = (iv0) this.d.get(size2);
                    if (i >= 0 && i == iv0Var.r) {
                        if (!z) {
                            if (size2 == this.d.size() - 1) {
                                break;
                            }
                            size = size2 + 1;
                            break;
                        }
                        size = size2;
                        while (size > 0) {
                            iv0 iv0Var2 = (iv0) this.d.get(size - 1);
                            if (i < 0 || i != iv0Var2.r) {
                                break;
                            }
                            size--;
                        }
                        break;
                    }
                    size2--;
                }
            } else {
                size = z ? 0 : this.d.size() - 1;
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.d.size() - 1; size3 >= size; size3--) {
            arrayList.add((iv0) this.d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void N(iq5 iq5Var) {
        if (F(2)) {
            Log.v("FragmentManager", "remove: " + iq5Var + " nesting=" + iq5Var.I);
        }
        boolean zA = iq5Var.A();
        if (iq5Var.R && zA) {
            return;
        }
        gy0 gy0Var = this.c;
        synchronized (((ArrayList) gy0Var.t)) {
            ((ArrayList) gy0Var.t).remove(iq5Var);
        }
        iq5Var.C = false;
        if (G(iq5Var)) {
            this.D = true;
        }
        iq5Var.D = true;
        V(iq5Var);
    }

    public final void O(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            ds.r("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((iv0) arrayList.get(i)).o) {
                if (i2 != i) {
                    z(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((iv0) arrayList.get(i2)).o) {
                        i2++;
                    }
                }
                z(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            z(arrayList, arrayList2, i2, size);
        }
    }

    public final void P(Parcelable parcelable) {
        pe8 pe8Var;
        cr5 cr5Var;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.t.v.getClassLoader());
                this.k.put(str.substring(7), bundle2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.t.v.getClassLoader());
                arrayList.add((br5) bundle.getParcelable("state"));
            }
        }
        gy0 gy0Var = this.c;
        HashMap map = (HashMap) gy0Var.v;
        HashMap map2 = (HashMap) gy0Var.u;
        map.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            br5 br5Var = (br5) obj;
            map.put(br5Var.t, br5Var);
        }
        xq5 xq5Var = (xq5) bundle3.getParcelable("state");
        if (xq5Var == null) {
            return;
        }
        map2.clear();
        ArrayList arrayList2 = xq5Var.q;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (true) {
            pe8Var = this.l;
            if (i2 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i2);
            i2++;
            br5 br5Var2 = (br5) ((HashMap) gy0Var.v).remove((String) obj2);
            if (br5Var2 != null) {
                iq5 iq5Var = (iq5) this.L.b.get(br5Var2.t);
                if (iq5Var != null) {
                    if (F(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + iq5Var);
                    }
                    cr5Var = new cr5(pe8Var, gy0Var, iq5Var, br5Var2);
                } else {
                    cr5Var = new cr5(this.l, this.c, this.t.v.getClassLoader(), C(), br5Var2);
                }
                iq5 iq5VarJ = cr5Var.j();
                iq5VarJ.J = this;
                if (F(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + iq5VarJ.w + "): " + iq5VarJ);
                }
                cr5Var.m(this.t.v.getClassLoader());
                gy0Var.z(cr5Var);
                cr5Var.p(this.s);
            }
        }
        yq5 yq5Var = this.L;
        yq5Var.getClass();
        ArrayList arrayList3 = new ArrayList(yq5Var.b.values());
        int size3 = arrayList3.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            iq5 iq5Var2 = (iq5) obj3;
            if (map2.get(iq5Var2.w) == null) {
                if (F(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + iq5Var2 + " that was not found in the set of active Fragments " + xq5Var.q);
                }
                this.L.g(iq5Var2);
                iq5Var2.J = this;
                cr5 cr5Var2 = new cr5(pe8Var, gy0Var, iq5Var2);
                cr5Var2.p(1);
                cr5Var2.k();
                iq5Var2.D = true;
                cr5Var2.k();
            }
        }
        ArrayList arrayList4 = xq5Var.t;
        ((ArrayList) gy0Var.t).clear();
        if (arrayList4 != null) {
            int size4 = arrayList4.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList4.get(i4);
                i4++;
                String str3 = (String) obj4;
                iq5 iq5VarR = gy0Var.r(str3);
                if (iq5VarR == null) {
                    ds.r(lra.p("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (F(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + iq5VarR);
                }
                gy0Var.a(iq5VarR);
            }
        }
        if (xq5Var.u != null) {
            this.d = new ArrayList(xq5Var.u.length);
            int i5 = 0;
            while (true) {
                jv0[] jv0VarArr = xq5Var.u;
                if (i5 >= jv0VarArr.length) {
                    break;
                }
                iv0 iv0VarA = jv0VarArr[i5].a(this);
                if (F(2)) {
                    StringBuilder sbT = lra.t(i5, "restoreAllState: back stack #", " (index ");
                    sbT.append(iv0VarA.r);
                    sbT.append("): ");
                    sbT.append(iv0VarA);
                    Log.v("FragmentManager", sbT.toString());
                    PrintWriter printWriter = new PrintWriter(new af8());
                    iv0VarA.i("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(iv0VarA);
                i5++;
            }
        } else {
            this.d = null;
        }
        this.i.set(xq5Var.v);
        String str4 = xq5Var.w;
        if (str4 != null) {
            iq5 iq5VarR2 = gy0Var.r(str4);
            this.w = iq5VarR2;
            q(iq5VarR2);
        }
        ArrayList arrayList5 = xq5Var.x;
        if (arrayList5 != null) {
            for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                this.j.put((String) arrayList5.get(i6), (kv0) xq5Var.y.get(i6));
            }
        }
        this.C = new ArrayDeque(xq5Var.z);
    }

    public final Bundle Q() {
        jv0[] jv0VarArr;
        int i;
        ArrayList arrayList;
        int size;
        Bundle bundle = new Bundle();
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((jy3) it.next()).getClass();
        }
        Iterator it2 = e().iterator();
        while (it2.hasNext()) {
            ((jy3) it2.next()).c();
        }
        y(true);
        this.E = true;
        this.L.g = true;
        gy0 gy0Var = this.c;
        gy0Var.getClass();
        HashMap map = (HashMap) gy0Var.u;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (cr5 cr5Var : map.values()) {
            if (cr5Var != null) {
                iq5 iq5VarJ = cr5Var.j();
                cr5Var.o();
                arrayList2.add(iq5VarJ.w);
                if (F(2)) {
                    Log.v("FragmentManager", "Saved state of " + iq5VarJ + ": " + iq5VarJ.t);
                }
            }
        }
        gy0 gy0Var2 = this.c;
        gy0Var2.getClass();
        ArrayList arrayList3 = new ArrayList(((HashMap) gy0Var2.v).values());
        if (!arrayList3.isEmpty()) {
            gy0 gy0Var3 = this.c;
            synchronized (((ArrayList) gy0Var3.t)) {
                jv0VarArr = null;
                i = 0;
                if (((ArrayList) gy0Var3.t).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) gy0Var3.t).size());
                    ArrayList arrayList4 = (ArrayList) gy0Var3.t;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        iq5 iq5Var = (iq5) obj;
                        arrayList.add(iq5Var.w);
                        if (F(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + iq5Var.w + "): " + iq5Var);
                        }
                    }
                }
            }
            ArrayList arrayList5 = this.d;
            if (arrayList5 != null && (size = arrayList5.size()) > 0) {
                jv0VarArr = new jv0[size];
                for (int i3 = 0; i3 < size; i3++) {
                    jv0VarArr[i3] = new jv0((iv0) this.d.get(i3));
                    if (F(2)) {
                        StringBuilder sbT = lra.t(i3, "saveAllState: adding back stack #", ": ");
                        sbT.append(this.d.get(i3));
                        Log.v("FragmentManager", sbT.toString());
                    }
                }
            }
            xq5 xq5Var = new xq5();
            xq5Var.q = arrayList2;
            xq5Var.t = arrayList;
            xq5Var.u = jv0VarArr;
            xq5Var.v = this.i.get();
            iq5 iq5Var2 = this.w;
            if (iq5Var2 != null) {
                xq5Var.w = iq5Var2.w;
            }
            xq5Var.x.addAll(this.j.keySet());
            xq5Var.y.addAll(this.j.values());
            xq5Var.z = new ArrayList(this.C);
            bundle.putParcelable("state", xq5Var);
            for (String str : this.k.keySet()) {
                bundle.putBundle(bjb.p("result_", str), (Bundle) this.k.get(str));
            }
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj2 = arrayList3.get(i);
                i++;
                br5 br5Var = (br5) obj2;
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("state", br5Var);
                bundle.putBundle("fragment_" + br5Var.t, bundle2);
            }
        } else if (F(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final void R() {
        synchronized (this.a) {
            if (this.a.size() == 1) {
                this.t.w.removeCallbacks(this.M);
                this.t.w.post(this.M);
                Z();
            }
        }
    }

    public final void S(iq5 iq5Var, boolean z) {
        ViewGroup viewGroupB = B(iq5Var);
        if (viewGroupB == null || !(viewGroupB instanceof mq5)) {
            return;
        }
        ((mq5) viewGroupB).setDrawDisappearingViewsLast(!z);
    }

    public final void T(iq5 iq5Var, ds7 ds7Var) {
        if (iq5Var.equals(this.c.r(iq5Var.w)) && (iq5Var.K == null || iq5Var.J == this)) {
            iq5Var.c0 = ds7Var;
        } else {
            fn2.g("Fragment ", iq5Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void U(iq5 iq5Var) {
        if (iq5Var != null) {
            if (!iq5Var.equals(this.c.r(iq5Var.w)) || (iq5Var.K != null && iq5Var.J != this)) {
                fn2.g("Fragment ", iq5Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        iq5 iq5Var2 = this.w;
        this.w = iq5Var;
        q(iq5Var2);
        q(this.w);
    }

    public final void V(iq5 iq5Var) {
        ViewGroup viewGroupB = B(iq5Var);
        if (viewGroupB != null) {
            if (iq5Var.u() + iq5Var.t() + iq5Var.n() + iq5Var.m() > 0) {
                if (viewGroupB.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupB.setTag(R.id.visible_removing_fragment_view_tag, iq5Var);
                }
                ((iq5) viewGroupB.getTag(R.id.visible_removing_fragment_view_tag)).Y(iq5Var.s());
            }
        }
    }

    public final void X() {
        ArrayList arrayListT = this.c.t();
        int size = arrayListT.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListT.get(i);
            i++;
            cr5 cr5Var = (cr5) obj;
            iq5 iq5VarJ = cr5Var.j();
            if (iq5VarJ.W) {
                if (this.b) {
                    this.H = true;
                } else {
                    iq5VarJ.W = false;
                    cr5Var.k();
                }
            }
        }
    }

    public final void Y(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new af8());
        kq5 kq5Var = this.t;
        if (kq5Var == null) {
            try {
                v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            kq5Var.y.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    public final void Z() {
        synchronized (this.a) {
            if (!this.a.isEmpty()) {
                this.h.f(true);
                return;
            }
            vu0 vu0Var = this.h;
            ArrayList arrayList = this.d;
            vu0Var.f((arrayList != null ? arrayList.size() : 0) > 0 && I(this.v));
        }
    }

    public final cr5 a(iq5 iq5Var) {
        String str = iq5Var.b0;
        if (str != null) {
            fr5.c(iq5Var, str);
        }
        if (F(2)) {
            Log.v("FragmentManager", "add: " + iq5Var);
        }
        cr5 cr5VarF = f(iq5Var);
        iq5Var.J = this;
        gy0 gy0Var = this.c;
        gy0Var.z(cr5VarF);
        if (!iq5Var.R) {
            gy0Var.a(iq5Var);
            iq5Var.D = false;
            iq5Var.Z = false;
            if (G(iq5Var)) {
                this.D = true;
            }
        }
        return cr5VarF;
    }

    public final void b(kq5 kq5Var, ayc aycVar, iq5 iq5Var) {
        yq5 yq5Var;
        if (this.t != null) {
            ds.r("Already attached");
            return;
        }
        this.t = kq5Var;
        this.u = aycVar;
        this.v = iq5Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.m;
        if (iq5Var != null) {
            copyOnWriteArrayList.add(new sq5(iq5Var));
        } else if (kq5Var != null) {
            copyOnWriteArrayList.add(kq5Var);
        }
        if (this.v != null) {
            Z();
        }
        if (kq5Var != null) {
            goa goaVarB = kq5Var.y.b();
            this.g = goaVarB;
            goaVarB.a(iq5Var != null ? iq5Var : kq5Var, this.h);
        }
        if (iq5Var != null) {
            yq5 yq5Var2 = iq5Var.J.L;
            HashMap map = yq5Var2.c;
            yq5Var = (yq5) map.get(iq5Var.w);
            if (yq5Var == null) {
                yq5Var = new yq5(yq5Var2.e);
                map.put(iq5Var.w, yq5Var);
            }
            this.L = yq5Var;
        } else if (kq5Var != null) {
            uzi uziVarE = kq5Var.y.e();
            ug3 ug3Var = ug3.b;
            ug3Var.getClass();
            gy0 gy0Var = new gy0(uziVarE, yq5.h, ug3Var);
            kg2 kg2VarA = r1d.a(yq5.class);
            String strC = kg2VarA.c();
            if (strC == null) {
                ds.i("Local and anonymous classes can not be ViewModels");
                return;
            } else {
                yq5Var = (yq5) gy0Var.x(kg2VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strC));
                this.L = yq5Var;
            }
        } else {
            yq5Var = new yq5(false);
            this.L = yq5Var;
        }
        yq5 yq5Var3 = yq5Var;
        byte b = 1;
        yq5Var.g = this.E || this.F;
        this.c.w = yq5Var3;
        kq5 kq5Var2 = this.t;
        byte b2 = 3;
        if (kq5Var2 != null && iq5Var == null) {
            pq6 pq6VarF = kq5Var2.f();
            pq6VarF.H("android:support:fragments", new iw2(this, b2));
            Bundle bundleO = pq6VarF.o("android:support:fragments");
            if (bundleO != null) {
                P(bundleO);
            }
        }
        kq5 kq5Var3 = this.t;
        if (kq5Var3 != null) {
            nw2 nw2Var = kq5Var3.y.A;
            String strConcat = "FragmentManager:".concat(iq5Var != null ? tb2.q(new StringBuilder(), iq5Var.w, ":") : "");
            this.z = nw2Var.c(strConcat.concat("StartActivityForResult"), new pg(b2), new vgl((Object) this, (byte) 12));
            this.A = nw2Var.c(strConcat.concat("StartIntentSenderForResult"), new pg((byte) 5), new ehd(this));
            this.B = nw2Var.c(strConcat.concat("RequestPermissions"), new pg(b), new p26((Object) this, (byte) 14));
        }
        kq5 kq5Var4 = this.t;
        if (kq5Var4 != null) {
            lq5 lq5Var = kq5Var4.y;
            pq5 pq5Var = this.n;
            pq5Var.getClass();
            lq5Var.B.add(pq5Var);
        }
        kq5 kq5Var5 = this.t;
        if (kq5Var5 != null) {
            lq5 lq5Var2 = kq5Var5.y;
            pq5 pq5Var2 = this.o;
            pq5Var2.getClass();
            lq5Var2.C.add(pq5Var2);
        }
        kq5 kq5Var6 = this.t;
        if (kq5Var6 != null) {
            lq5 lq5Var3 = kq5Var6.y;
            pq5 pq5Var3 = this.p;
            pq5Var3.getClass();
            lq5Var3.E.add(pq5Var3);
        }
        kq5 kq5Var7 = this.t;
        if (kq5Var7 != null) {
            lq5 lq5Var4 = kq5Var7.y;
            pq5 pq5Var4 = this.q;
            pq5Var4.getClass();
            lq5Var4.F.add(pq5Var4);
        }
        kq5 kq5Var8 = this.t;
        if (kq5Var8 == null || iq5Var != null) {
            return;
        }
        lq5 lq5Var5 = kq5Var8.y;
        qq5 qq5Var = this.r;
        qq5Var.getClass();
        ai2 ai2Var = lq5Var5.u;
        ((CopyOnWriteArrayList) ai2Var.u).add(qq5Var);
        ((Runnable) ai2Var.t).run();
    }

    public final void c(iq5 iq5Var) {
        if (F(2)) {
            Log.v("FragmentManager", "attach: " + iq5Var);
        }
        if (iq5Var.R) {
            iq5Var.R = false;
            if (iq5Var.C) {
                return;
            }
            this.c.a(iq5Var);
            if (F(2)) {
                Log.v("FragmentManager", "add from attach: " + iq5Var);
            }
            if (G(iq5Var)) {
                this.D = true;
            }
        }
    }

    public final void d() {
        this.b = false;
        this.J.clear();
        this.I.clear();
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        ArrayList arrayListT = this.c.t();
        int size = arrayListT.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListT.get(i);
            i++;
            ViewGroup viewGroup = ((cr5) obj).j().V;
            if (viewGroup != null) {
                hashSet.add(jy3.d(viewGroup, D()));
            }
        }
        return hashSet;
    }

    public final cr5 f(iq5 iq5Var) {
        String str = iq5Var.w;
        gy0 gy0Var = this.c;
        cr5 cr5Var = (cr5) ((HashMap) gy0Var.u).get(str);
        if (cr5Var != null) {
            return cr5Var;
        }
        cr5 cr5Var2 = new cr5(this.l, gy0Var, iq5Var);
        cr5Var2.m(this.t.v.getClassLoader());
        cr5Var2.p(this.s);
        return cr5Var2;
    }

    public final void g(iq5 iq5Var) {
        if (F(2)) {
            Log.v("FragmentManager", "detach: " + iq5Var);
        }
        if (iq5Var.R) {
            return;
        }
        iq5Var.R = true;
        if (iq5Var.C) {
            if (F(2)) {
                Log.v("FragmentManager", "remove from detach: " + iq5Var);
            }
            gy0 gy0Var = this.c;
            synchronized (((ArrayList) gy0Var.t)) {
                ((ArrayList) gy0Var.t).remove(iq5Var);
            }
            iq5Var.C = false;
            if (G(iq5Var)) {
                this.D = true;
            }
            V(iq5Var);
        }
    }

    public final void h(boolean z) {
        if (z && this.t != null) {
            Y(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (iq5 iq5Var : this.c.w()) {
            if (iq5Var != null) {
                iq5Var.N();
                if (z) {
                    iq5Var.L.h(true);
                }
            }
        }
    }

    public final boolean i() {
        if (this.s < 1) {
            return false;
        }
        for (iq5 iq5Var : this.c.w()) {
            if (iq5Var != null && iq5Var.O()) {
                return true;
            }
        }
        return false;
    }

    public final boolean j() {
        if (this.s < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (iq5 iq5Var : this.c.w()) {
            if (iq5Var != null && iq5Var.B() && iq5Var.P()) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(iq5Var);
                z = true;
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                iq5 iq5Var2 = (iq5) this.e.get(i);
                if (arrayList == null || !arrayList.contains(iq5Var2)) {
                    iq5Var2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    public final void k() throws Exception {
        boolean zIsChangingConfigurations = true;
        this.G = true;
        y(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((jy3) it.next()).c();
        }
        kq5 kq5Var = this.t;
        gy0 gy0Var = this.c;
        if (kq5Var != null) {
            zIsChangingConfigurations = ((yq5) gy0Var.w).f;
        } else {
            Context context = kq5Var.v;
            if (context instanceof Activity) {
                zIsChangingConfigurations = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it2 = this.j.values().iterator();
            while (it2.hasNext()) {
                ArrayList arrayList = ((kv0) it2.next()).q;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String str = (String) obj;
                    yq5 yq5Var = (yq5) gy0Var.w;
                    yq5Var.getClass();
                    if (F(3)) {
                        Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
                    }
                    yq5Var.f(str);
                }
            }
        }
        t(-1);
        kq5 kq5Var2 = this.t;
        if (kq5Var2 != null) {
            lq5 lq5Var = kq5Var2.y;
            pq5 pq5Var = this.o;
            pq5Var.getClass();
            lq5Var.C.remove(pq5Var);
        }
        kq5 kq5Var3 = this.t;
        if (kq5Var3 != null) {
            lq5 lq5Var2 = kq5Var3.y;
            pq5 pq5Var2 = this.n;
            pq5Var2.getClass();
            lq5Var2.B.remove(pq5Var2);
        }
        kq5 kq5Var4 = this.t;
        if (kq5Var4 != null) {
            lq5 lq5Var3 = kq5Var4.y;
            pq5 pq5Var3 = this.p;
            pq5Var3.getClass();
            lq5Var3.E.remove(pq5Var3);
        }
        kq5 kq5Var5 = this.t;
        if (kq5Var5 != null) {
            lq5 lq5Var4 = kq5Var5.y;
            pq5 pq5Var4 = this.q;
            pq5Var4.getClass();
            lq5Var4.F.remove(pq5Var4);
        }
        kq5 kq5Var6 = this.t;
        if (kq5Var6 != null && this.v == null) {
            lq5 lq5Var5 = kq5Var6.y;
            qq5 qq5Var = this.r;
            qq5Var.getClass();
            ai2 ai2Var = lq5Var5.u;
            ((CopyOnWriteArrayList) ai2Var.u).remove(qq5Var);
            lra.z(((HashMap) ai2Var.v).remove(qq5Var));
            ((Runnable) ai2Var.t).run();
        }
        this.t = null;
        this.u = null;
        this.v = null;
        if (this.g != null) {
            this.h.e();
            this.g = null;
        }
        zg zgVar = this.z;
        if (zgVar != null) {
            zgVar.k0();
            this.A.k0();
            this.B.k0();
        }
    }

    public final void l(boolean z) {
        if (z && this.t != null) {
            Y(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (iq5 iq5Var : this.c.w()) {
            if (iq5Var != null) {
                iq5Var.R();
                if (z) {
                    iq5Var.L.l(true);
                }
            }
        }
    }

    public final void m(boolean z) {
        if (z && this.t != null) {
            Y(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (iq5 iq5Var : this.c.w()) {
            if (iq5Var != null && z) {
                iq5Var.L.m(true);
            }
        }
    }

    public final void n() {
        ArrayList arrayListU = this.c.u();
        int size = arrayListU.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListU.get(i);
            i++;
            iq5 iq5Var = (iq5) obj;
            if (iq5Var != null) {
                iq5Var.z();
                iq5Var.L.n();
            }
        }
    }

    public final boolean o() {
        if (this.s < 1) {
            return false;
        }
        for (iq5 iq5Var : this.c.w()) {
            if (iq5Var != null && iq5Var.S()) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        if (this.s >= 1) {
            for (iq5 iq5Var : this.c.w()) {
                if (iq5Var != null) {
                    iq5Var.T();
                }
            }
        }
    }

    public final void q(iq5 iq5Var) {
        if (iq5Var != null) {
            if (iq5Var.equals(this.c.r(iq5Var.w))) {
                iq5Var.V();
            }
        }
    }

    public final void r(boolean z) {
        if (z && this.t != null) {
            Y(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (iq5 iq5Var : this.c.w()) {
            if (iq5Var != null && z) {
                iq5Var.L.r(true);
            }
        }
    }

    public final boolean s() {
        boolean z = false;
        if (this.s < 1) {
            return false;
        }
        for (iq5 iq5Var : this.c.w()) {
            if (iq5Var != null && iq5Var.B() && iq5Var.U()) {
                z = true;
            }
        }
        return z;
    }

    public final void t(int i) {
        try {
            this.b = true;
            for (cr5 cr5Var : ((HashMap) this.c.u).values()) {
                if (cr5Var != null) {
                    cr5Var.p(i);
                }
            }
            J(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((jy3) it.next()).c();
            }
            this.b = false;
            y(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        iq5 iq5Var = this.v;
        if (iq5Var != null) {
            sb.append(iq5Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.v)));
            sb.append("}");
        } else {
            kq5 kq5Var = this.t;
            if (kq5Var != null) {
                sb.append(kq5Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.t)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u() {
        if (this.H) {
            this.H = false;
            X();
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String strD = bjb.D(str, "    ");
        gy0 gy0Var = this.c;
        ArrayList arrayList = (ArrayList) gy0Var.t;
        String strD2 = bjb.D(str, "    ");
        HashMap map = (HashMap) gy0Var.u;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (cr5 cr5Var : map.values()) {
                printWriter.print(str);
                if (cr5Var != null) {
                    iq5 iq5VarJ = cr5Var.j();
                    printWriter.println(iq5VarJ);
                    iq5VarJ.g(strD2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                iq5 iq5Var = (iq5) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(iq5Var.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                iq5 iq5Var2 = (iq5) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(iq5Var2.toString());
            }
        }
        ArrayList arrayList3 = this.d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                iv0 iv0Var = (iv0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(iv0Var.toString());
                iv0Var.h(strD, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.a) {
            int size4 = this.a.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i4 = 0; i4 < size4; i4++) {
                    Object obj = (uq5) this.a.get(i4);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i4);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.t);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.u);
        if (this.v != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.v);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.s);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.E);
        printWriter.print(" mStopped=");
        printWriter.print(this.F);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.G);
        if (this.D) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.D);
        }
    }

    public final void w(uq5 uq5Var, boolean z) {
        if (!z) {
            if (this.t == null) {
                if (this.G) {
                    ds.r("FragmentManager has been destroyed");
                    return;
                } else {
                    ds.r("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (this.E || this.F) {
                ds.r("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            if (this.t == null) {
                if (!z) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.a.add(uq5Var);
                R();
            }
        }
    }

    public final void x(boolean z) {
        if (this.b) {
            ds.r("FragmentManager is already executing transactions");
            return;
        }
        if (this.t == null) {
            if (this.G) {
                ds.r("FragmentManager has been destroyed");
                return;
            } else {
                ds.r("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.t.w.getLooper()) {
            ds.r("Must be called from main thread of fragment host");
            return;
        }
        if (!z && (this.E || this.F)) {
            ds.r("Can not perform this action after onSaveInstanceState");
        } else if (this.I == null) {
            this.I = new ArrayList();
            this.J = new ArrayList();
        }
    }

    public final boolean y(boolean z) {
        boolean zA;
        x(z);
        boolean z2 = false;
        while (true) {
            ArrayList arrayList = this.I;
            ArrayList arrayList2 = this.J;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.a.size();
                        zA = false;
                        for (int i = 0; i < size; i++) {
                            zA |= ((uq5) this.a.get(i)).a(arrayList, arrayList2);
                        }
                        this.a.clear();
                        this.t.w.removeCallbacks(this.M);
                    } catch (Throwable th) {
                        this.a.clear();
                        this.t.w.removeCallbacks(this.M);
                        throw th;
                    }
                }
            }
            if (!zA) {
                Z();
                u();
                ((HashMap) this.c.u).values().removeAll(Collections.singleton(null));
                return z2;
            }
            z2 = true;
            this.b = true;
            try {
                O(this.I, this.J);
                d();
            } catch (Throwable th2) {
                d();
                throw th2;
            }
        }
    }

    public final void z(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        ViewGroup viewGroup;
        boolean z = ((iv0) arrayList.get(i)).o;
        ArrayList arrayList3 = this.K;
        if (arrayList3 == null) {
            this.K = new ArrayList();
        } else {
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.K;
        gy0 gy0Var = this.c;
        arrayList4.addAll(gy0Var.w());
        iq5 iq5VarL = this.w;
        boolean z2 = false;
        for (int i3 = i; i3 < i2; i3++) {
            iv0 iv0Var = (iv0) arrayList.get(i3);
            boolean zBooleanValue = ((Boolean) arrayList2.get(i3)).booleanValue();
            ArrayList arrayList5 = this.K;
            iq5VarL = !zBooleanValue ? iv0Var.l(arrayList5, iq5VarL) : iv0Var.n(arrayList5, iq5VarL);
            z2 = z2 || iv0Var.g;
        }
        this.K.clear();
        if (!z && this.s >= 1) {
            for (int i4 = i; i4 < i2; i4++) {
                ArrayList arrayList6 = ((iv0) arrayList.get(i4)).a;
                int size = arrayList6.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList6.get(i5);
                    i5++;
                    iq5 iq5Var = ((gr5) obj).b;
                    if (iq5Var != null && iq5Var.J != null) {
                        gy0Var.z(f(iq5Var));
                    }
                }
            }
        }
        for (int i6 = i; i6 < i2; i6++) {
            iv0 iv0Var2 = (iv0) arrayList.get(i6);
            if (((Boolean) arrayList2.get(i6)).booleanValue()) {
                iv0Var2.d(-1);
                iv0Var2.k();
            } else {
                iv0Var2.d(1);
                iv0Var2.j();
            }
        }
        boolean zBooleanValue2 = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
        for (int i7 = i; i7 < i2; i7++) {
            iv0 iv0Var3 = (iv0) arrayList.get(i7);
            if (zBooleanValue2) {
                for (int size2 = iv0Var3.a.size() - 1; size2 >= 0; size2--) {
                    iq5 iq5Var2 = ((gr5) iv0Var3.a.get(size2)).b;
                    if (iq5Var2 != null) {
                        f(iq5Var2).k();
                    }
                }
            } else {
                ArrayList arrayList7 = iv0Var3.a;
                int size3 = arrayList7.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj2 = arrayList7.get(i8);
                    i8++;
                    iq5 iq5Var3 = ((gr5) obj2).b;
                    if (iq5Var3 != null) {
                        f(iq5Var3).k();
                    }
                }
            }
        }
        J(this.s, true);
        HashSet<jy3> hashSet = new HashSet();
        for (int i9 = i; i9 < i2; i9++) {
            ArrayList arrayList8 = ((iv0) arrayList.get(i9)).a;
            int size4 = arrayList8.size();
            int i10 = 0;
            while (i10 < size4) {
                Object obj3 = arrayList8.get(i10);
                i10++;
                iq5 iq5Var4 = ((gr5) obj3).b;
                if (iq5Var4 != null && (viewGroup = iq5Var4.V) != null) {
                    hashSet.add(jy3.e(viewGroup, this));
                }
            }
        }
        for (jy3 jy3Var : hashSet) {
            jy3Var.h(zBooleanValue2);
            jy3Var.f();
            jy3Var.b();
        }
        while (i < i2) {
            iv0 iv0Var4 = (iv0) arrayList.get(i);
            if (((Boolean) arrayList2.get(i)).booleanValue() && iv0Var4.r >= 0) {
                iv0Var4.r = -1;
            }
            iv0Var4.getClass();
            i++;
        }
    }
}
