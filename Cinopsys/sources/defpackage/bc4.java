package defpackage;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class bc4 {
    public static HandlerThread e;
    public static Handler f;
    public boolean a;
    public Object b;
    public Object c;
    public Object d;

    public bc4(byte b) {
        switch (b) {
            case 3:
                this.c = new Object();
                this.b = new ArrayList();
                this.d = new ArrayList();
                this.a = true;
                break;
            default:
                this.c = new SparseIntArray[9];
                this.b = new ArrayList();
                this.d = new nr5(this);
                this.a = true;
                break;
        }
    }

    public final void a() {
        kc4 kc4Var = (kc4) this.d;
        synchronized (kc4Var) {
            if (this.a) {
                throw new IllegalStateException("Check failed.");
            }
            if (e77.i(((dc4) this.c).g, this)) {
                kc4Var.g(this, false);
            }
            this.a = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ja3 ja3Var) {
        jg7 jg7Var;
        boolean z;
        if (ja3Var instanceof jg7) {
            jg7Var = (jg7) ja3Var;
            int i = jg7Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                jg7Var.x = i - Integer.MIN_VALUE;
            } else {
                jg7Var = new jg7(this, ja3Var);
            }
        } else {
            jg7Var = new jg7(this, ja3Var);
        }
        Object obj = jg7Var.v;
        jc3 jc3Var = jc3.q;
        int i2 = jg7Var.x;
        if (i2 == 0) {
            d26.N(obj);
            synchronized (this.c) {
                z = this.a;
            }
            if (z) {
                return woi.a;
            }
            jg7Var.x = 1;
            fy1 fy1Var = new fy1(1, ayc.J(jg7Var));
            fy1Var.w();
            synchronized (this.c) {
                ((ArrayList) this.b).add(fy1Var);
            }
            fy1Var.y(new gl5(this, fy1Var, (byte) 9));
            if (fy1Var.t() == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    public final void c() {
        kc4 kc4Var = (kc4) this.d;
        synchronized (kc4Var) {
            if (this.a) {
                throw new IllegalStateException("Check failed.");
            }
            if (e77.i(((dc4) this.c).g, this)) {
                kc4Var.g(this, true);
            }
            this.a = true;
        }
    }

    public final void d(boolean z) {
        lc4 lc4Var = (lc4) this.d;
        synchronized (lc4Var.z) {
            if (this.a) {
                throw new IllegalStateException("editor is closed");
            }
            if (e77.i(((ec4) this.c).g, this)) {
                lc4Var.c(this, z);
            }
            this.a = true;
        }
    }

    public final void e() {
        dc4 dc4Var = (dc4) this.c;
        if (e77.i(dc4Var.g, this)) {
            kc4 kc4Var = (kc4) this.d;
            if (kc4Var.D) {
                kc4Var.g(this, false);
            } else {
                dc4Var.f = true;
            }
        }
    }

    public final p6b f(int i) {
        p6b p6bVar;
        lc4 lc4Var = (lc4) this.d;
        synchronized (lc4Var.z) {
            if (this.a) {
                throw new IllegalStateException("editor is closed");
            }
            ((boolean[]) this.b)[i] = true;
            Object obj = ((ec4) this.c).d.get(i);
            dq4.h(lc4Var.I, (p6b) obj);
            p6bVar = (p6b) obj;
        }
        return p6bVar;
    }

    public final ssf g(int i) {
        wi1 wi1Var;
        kc4 kc4Var = (kc4) this.d;
        synchronized (kc4Var) {
            if (this.a) {
                throw new IllegalStateException("Check failed.");
            }
            if (e77.i(((dc4) this.c).g, this)) {
                if (!((dc4) this.c).e) {
                    boolean[] zArr = (boolean[]) this.b;
                    zArr.getClass();
                    zArr[i] = true;
                }
                p6b p6bVar = (p6b) ((dc4) this.c).d.get(i);
                try {
                    ic4 ic4Var = kc4Var.t;
                    ic4Var.getClass();
                    p6bVar.getClass();
                    return new t35(ic4Var.B(p6bVar, false), new ju0((Object) kc4Var, (Object) this, (byte) 7));
                } catch (FileNotFoundException unused) {
                    wi1Var = new wi1();
                }
            } else {
                wi1Var = new wi1();
            }
            return wi1Var;
        }
    }

    public final String h() {
        if (!this.a) {
            this.a = true;
            h3l h3lVar = (h3l) this.d;
            this.b = h3lVar.e0().getString((String) this.c, null);
        }
        return (String) this.b;
    }

    public final void i(String str) {
        SharedPreferences.Editor editorEdit = ((h3l) this.d).e0().edit();
        editorEdit.putString((String) this.c, str);
        editorEdit.apply();
        this.b = str;
    }

    public bc4(lb5 lb5Var, boolean z) {
        this.d = lb5Var;
        this.b = new AtomicReference(null);
        this.a = z;
        this.c = new AtomicMarkableReference(new ce7(z ? 8192 : 1024), false);
    }

    public bc4(h3l h3lVar, String str) {
        this.d = h3lVar;
        ual.m(str);
        this.c = str;
    }

    public bc4(lc4 lc4Var, ec4 ec4Var) {
        this.d = lc4Var;
        this.c = ec4Var;
        this.b = new boolean[2];
    }

    public bc4(kc4 kc4Var, dc4 dc4Var) {
        boolean[] zArr;
        this.d = kc4Var;
        this.c = dc4Var;
        if (dc4Var.e) {
            zArr = null;
        } else {
            kc4Var.getClass();
            zArr = new boolean[2];
        }
        this.b = zArr;
    }
}
