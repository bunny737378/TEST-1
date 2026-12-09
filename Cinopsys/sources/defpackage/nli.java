package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class nli {
    public static final psi k = rn3.o("http://localhost");
    public String a;
    public boolean b;
    public int c;
    public pli d;
    public String e;
    public String f;
    public String g;
    public List h;
    public ra6 i;
    public p26 j;

    /* JADX WARN: Multi-variable type inference failed */
    public nli() {
        x3b.b.getClass();
        w3b.b.getClass();
        this.a = "";
        this.b = false;
        this.c = 0;
        this.d = null;
        this.e = null;
        this.f = null;
        dh0 dh0Var = cj2.a;
        Charset charset = g52.a;
        charset.getClass();
        byte[] bArrZ = rn3.Z("", charset);
        StringBuilder sb = new StringBuilder(bArrZ.length);
        for (byte b : bArrZ) {
            if (b == 32) {
                sb.append("%20");
            } else if (cj2.a.a(b) || cj2.c.a(b)) {
                sb.append((char) b);
            } else {
                cj2.a(sb, b);
            }
        }
        this.g = sb.toString();
        mp4 mp4Var = mp4.q;
        this.h = new ArrayList(rl2.t0(mp4Var, 10));
        ra6 ra6Var = new ra6((byte) 1);
        while (true) {
            lp4 lp4Var = lp4.q;
            if (!lp4Var.hasNext()) {
                this.i = ra6Var;
                this.j = new p26((Object) ra6Var, (byte) 29);
                return;
            } else {
                String str = (String) lp4Var.next();
                str.getClass();
                ra6Var.f(cj2.f(str, false), new ArrayList(rl2.t0(mp4Var, 10)));
            }
        }
    }

    public final void a() {
        if (this.a.length() > 0 || d().q.equals("file")) {
            return;
        }
        psi psiVar = k;
        this.a = psiVar.q;
        if (this.d == null) {
            this.d = psiVar.x;
        }
        if (this.c == 0) {
            e(psiVar.t);
        }
    }

    public final psi b() {
        a();
        pli pliVar = this.d;
        String str = this.a;
        int i = this.c;
        List list = this.h;
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(cj2.d((String) it.next()));
        }
        x3b x3bVarU = ayc.u((ra6) this.j.t);
        String strE = cj2.e(0, 0, 15, this.g);
        String str2 = this.e;
        String strD = str2 != null ? cj2.d(str2) : null;
        String str3 = this.f;
        return new psi(pliVar, str, i, arrayList, x3bVarU, strE, strD, str3 != null ? cj2.d(str3) : null, c());
    }

    public final String c() {
        a();
        StringBuilder sb = new StringBuilder(256);
        bf3.d(this, sb);
        return sb.toString();
    }

    public final pli d() {
        pli pliVar = this.d;
        if (pliVar != null) {
            return pliVar;
        }
        pli pliVar2 = pli.u;
        return pli.u;
    }

    public final void e(int i) {
        if (i < 0 || i >= 65536) {
            ds.g(bjb.C(i, "Port must be between 0 and 65535, or 0 if not set. Provided: "));
        } else {
            this.c = i;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(256);
        bf3.d(this, sb);
        return sb.toString();
    }
}
