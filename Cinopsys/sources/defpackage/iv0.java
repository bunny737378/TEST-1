package defpackage;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class iv0 implements uq5 {
    public final ArrayList a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public String h;
    public int i;
    public CharSequence j;
    public int k;
    public CharSequence l;
    public ArrayList m;
    public ArrayList n;
    public boolean o;
    public final wq5 p;
    public boolean q;
    public int r;

    public iv0(wq5 wq5Var) {
        wq5Var.C();
        kq5 kq5Var = wq5Var.t;
        if (kq5Var != null) {
            kq5Var.v.getClassLoader();
        }
        this.a = new ArrayList();
        this.o = false;
        this.r = -1;
        this.p = wq5Var;
    }

    @Override // defpackage.uq5
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (wq5.F(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        wq5 wq5Var = this.p;
        ArrayList arrayList3 = wq5Var.d;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            wq5Var.d = arrayList3;
        }
        arrayList3.add(this);
        return true;
    }

    public final void b(mq5 mq5Var, iq5 iq5Var, String str) {
        iq5Var.V = mq5Var;
        g(mq5Var.getId(), iq5Var, str);
    }

    public final void c(gr5 gr5Var) {
        this.a.add(gr5Var);
        gr5Var.d = this.b;
        gr5Var.e = this.c;
        gr5Var.f = this.d;
        gr5Var.g = this.e;
    }

    public final void d(int i) {
        if (this.g) {
            if (wq5.F(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                gr5 gr5Var = (gr5) arrayList.get(i2);
                iq5 iq5Var = gr5Var.b;
                if (iq5Var != null) {
                    iq5Var.I += i;
                    if (wq5.F(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + gr5Var.b + " to " + gr5Var.b.I);
                    }
                }
            }
        }
    }

    public final int e(boolean z) {
        if (this.q) {
            ds.r("commit already called");
            return 0;
        }
        if (wq5.F(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new af8());
            i("  ", printWriter, true);
            printWriter.close();
        }
        this.q = true;
        boolean z2 = this.g;
        wq5 wq5Var = this.p;
        if (z2) {
            this.r = wq5Var.i.getAndIncrement();
        } else {
            this.r = -1;
        }
        wq5Var.w(this, z);
        return this.r;
    }

    public final void f() {
        if (this.g) {
            ds.r("This transaction is already being added to the back stack");
            return;
        }
        wq5 wq5Var = this.p;
        if (wq5Var.t == null || wq5Var.G) {
            return;
        }
        wq5Var.x(true);
        a(wq5Var.I, wq5Var.J);
        wq5Var.b = true;
        try {
            wq5Var.O(wq5Var.I, wq5Var.J);
            wq5Var.d();
            wq5Var.Z();
            wq5Var.u();
            ((HashMap) wq5Var.c.u).values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            wq5Var.d();
            throw th;
        }
    }

    public final void g(int i, iq5 iq5Var, String str) {
        String str2 = iq5Var.b0;
        if (str2 != null) {
            fr5.c(iq5Var, str2);
        }
        Class<?> cls = iq5Var.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = iq5Var.P;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(iq5Var);
                sb.append(": was ");
                ds.r(bjb.t(sb, iq5Var.P, " now ", str));
                return;
            }
            iq5Var.P = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + iq5Var + " with tag " + str + " to container view with no id");
            }
            int i2 = iq5Var.N;
            if (i2 != 0 && i2 != i) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(iq5Var);
                int i3 = iq5Var.N;
                sb2.append(": was ");
                sb2.append(i3);
                sb2.append(" now ");
                sb2.append(i);
                throw new IllegalStateException(sb2.toString());
            }
            iq5Var.N = i;
            iq5Var.O = i;
        }
        c(new gr5(1, iq5Var));
        iq5Var.J = this.p;
    }

    public final void h(String str, PrintWriter printWriter) {
        i(str, printWriter, true);
    }

    public final void i(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.h);
            printWriter.print(" mIndex=");
            printWriter.print(this.r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.q);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.i != 0 || this.j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.j);
            }
            if (this.k != 0 || this.l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.l);
            }
        }
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            gr5 gr5Var = (gr5) arrayList.get(i);
            switch (gr5Var.a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + gr5Var.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(gr5Var.b);
            if (z) {
                if (gr5Var.d != 0 || gr5Var.e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(gr5Var.d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(gr5Var.e));
                }
                if (gr5Var.f != 0 || gr5Var.g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(gr5Var.f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(gr5Var.g));
                }
            }
        }
    }

    public final void j() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            gr5 gr5Var = (gr5) arrayList.get(i);
            iq5 iq5Var = gr5Var.b;
            if (iq5Var != null) {
                iq5Var.Y(false);
                int i2 = this.f;
                if (iq5Var.Y != null || i2 != 0) {
                    iq5Var.i();
                    iq5Var.Y.getClass();
                }
                iq5Var.i();
                iq5Var.Y.getClass();
            }
            int i3 = gr5Var.a;
            wq5 wq5Var = this.p;
            switch (i3) {
                case 1:
                    iq5Var.X(gr5Var.d, gr5Var.e, gr5Var.f, gr5Var.g);
                    wq5Var.S(iq5Var, false);
                    wq5Var.a(iq5Var);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + gr5Var.a);
                case 3:
                    iq5Var.X(gr5Var.d, gr5Var.e, gr5Var.f, gr5Var.g);
                    wq5Var.N(iq5Var);
                    break;
                case 4:
                    iq5Var.X(gr5Var.d, gr5Var.e, gr5Var.f, gr5Var.g);
                    wq5Var.E(iq5Var);
                    break;
                case 5:
                    iq5Var.X(gr5Var.d, gr5Var.e, gr5Var.f, gr5Var.g);
                    wq5Var.S(iq5Var, false);
                    wq5.W(iq5Var);
                    break;
                case 6:
                    iq5Var.X(gr5Var.d, gr5Var.e, gr5Var.f, gr5Var.g);
                    wq5Var.g(iq5Var);
                    break;
                case 7:
                    iq5Var.X(gr5Var.d, gr5Var.e, gr5Var.f, gr5Var.g);
                    wq5Var.S(iq5Var, false);
                    wq5Var.c(iq5Var);
                    break;
                case 8:
                    wq5Var.U(iq5Var);
                    break;
                case 9:
                    wq5Var.U(null);
                    break;
                case 10:
                    wq5Var.T(iq5Var, gr5Var.i);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[PHI: r7
      0x0031: PHI (r7v7 char) = (r7v6 char), (r7v8 char) binds: [B:8:0x001f, B:13:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    public final void k() {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            gr5 gr5Var = (gr5) arrayList.get(size);
            iq5 iq5Var = gr5Var.b;
            if (iq5Var != null) {
                iq5Var.Y(true);
                int i = this.f;
                char c = 8194;
                char c2 = 4097;
                if (i != 4097) {
                    if (i != 8194) {
                        c = 4100;
                        c2 = 8197;
                        if (i != 8197) {
                            if (i == 4099) {
                                c = 4099;
                            } else if (i != 4100) {
                                c = 0;
                            } else {
                                c = c2;
                            }
                        }
                    } else {
                        c = c2;
                    }
                }
                if (iq5Var.Y != null || c != 0) {
                    iq5Var.i();
                    iq5Var.Y.getClass();
                }
                iq5Var.i();
                iq5Var.Y.getClass();
            }
            int i2 = gr5Var.a;
            wq5 wq5Var = this.p;
            switch (i2) {
                case 1:
                    iq5Var.X(gr5Var.d, gr5Var.e, gr5Var.f, gr5Var.g);
                    wq5Var.S(iq5Var, true);
                    wq5Var.N(iq5Var);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + gr5Var.a);
                case 3:
                    iq5Var.X(gr5Var.d, gr5Var.e, gr5Var.f, gr5Var.g);
                    wq5Var.a(iq5Var);
                    break;
                case 4:
                    iq5Var.X(gr5Var.d, gr5Var.e, gr5Var.f, gr5Var.g);
                    wq5.W(iq5Var);
                    break;
                case 5:
                    iq5Var.X(gr5Var.d, gr5Var.e, gr5Var.f, gr5Var.g);
                    wq5Var.S(iq5Var, true);
                    wq5Var.E(iq5Var);
                    break;
                case 6:
                    iq5Var.X(gr5Var.d, gr5Var.e, gr5Var.f, gr5Var.g);
                    wq5Var.c(iq5Var);
                    break;
                case 7:
                    iq5Var.X(gr5Var.d, gr5Var.e, gr5Var.f, gr5Var.g);
                    wq5Var.S(iq5Var, true);
                    wq5Var.g(iq5Var);
                    break;
                case 8:
                    wq5Var.U(null);
                    break;
                case 9:
                    wq5Var.U(iq5Var);
                    break;
                case 10:
                    wq5Var.T(iq5Var, gr5Var.h);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a9  */
    public final iq5 l(ArrayList arrayList, iq5 iq5Var) {
        int i = 0;
        iq5 iq5Var2 = iq5Var;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.a;
            if (i2 >= arrayList2.size()) {
                return iq5Var2;
            }
            gr5 gr5Var = (gr5) arrayList2.get(i2);
            int i3 = gr5Var.a;
            if (i3 == 1) {
                arrayList.add(gr5Var.b);
            } else if (i3 == 2) {
                iq5 iq5Var3 = gr5Var.b;
                int i4 = iq5Var3.O;
                int size = arrayList.size() - 1;
                int i5 = i;
                while (size >= 0) {
                    iq5 iq5Var4 = (iq5) arrayList.get(size);
                    if (iq5Var4.O == i4) {
                        if (iq5Var4 == iq5Var3) {
                            i5 = 1;
                        } else {
                            if (iq5Var4 == iq5Var2) {
                                arrayList2.add(i2, new gr5(9, iq5Var4, i));
                                i2++;
                                iq5Var2 = null;
                            }
                            gr5 gr5Var2 = new gr5(3, iq5Var4, i);
                            gr5Var2.d = gr5Var.d;
                            gr5Var2.f = gr5Var.f;
                            gr5Var2.e = gr5Var.e;
                            gr5Var2.g = gr5Var.g;
                            arrayList2.add(i2, gr5Var2);
                            arrayList.remove(iq5Var4);
                            i2++;
                        }
                    }
                    size--;
                    i = 0;
                }
                if (i5 != 0) {
                    arrayList2.remove(i2);
                    i2--;
                } else {
                    gr5Var.a = 1;
                    gr5Var.c = true;
                    arrayList.add(iq5Var3);
                }
            } else if (i3 == 3 || i3 == 6) {
                arrayList.remove(gr5Var.b);
                iq5 iq5Var5 = gr5Var.b;
                if (iq5Var5 == iq5Var2) {
                    arrayList2.add(i2, new gr5(9, iq5Var5));
                    i2++;
                    iq5Var2 = null;
                }
            } else if (i3 == 7) {
                arrayList.add(gr5Var.b);
            } else if (i3 == 8) {
                arrayList2.add(i2, new gr5(9, iq5Var2, i));
                gr5Var.c = true;
                i2++;
                iq5Var2 = gr5Var.b;
            }
            i2++;
            i = 0;
        }
    }

    public final void m() {
        this.o = true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    public final iq5 n(ArrayList arrayList, iq5 iq5Var) {
        ArrayList arrayList2 = this.a;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            gr5 gr5Var = (gr5) arrayList2.get(size);
            int i = gr5Var.a;
            if (i == 1) {
                arrayList.remove(gr5Var.b);
            } else if (i != 3) {
                switch (i) {
                    case 6:
                        arrayList.add(gr5Var.b);
                        break;
                    case 7:
                        arrayList.remove(gr5Var.b);
                        break;
                    case 8:
                        iq5Var = null;
                        break;
                    case 9:
                        iq5Var = gr5Var.b;
                        break;
                    case 10:
                        gr5Var.i = gr5Var.h;
                        break;
                }
            } else {
                arrayList.add(gr5Var.b);
            }
        }
        return iq5Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.r >= 0) {
            sb.append(" #");
            sb.append(this.r);
        }
        if (this.h != null) {
            sb.append(" ");
            sb.append(this.h);
        }
        sb.append("}");
        return sb.toString();
    }
}
