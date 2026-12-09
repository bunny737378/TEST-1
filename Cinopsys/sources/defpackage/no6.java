package defpackage;

import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public final class no6 implements a67 {
    public final pp6 a;
    public volatile Set b = tp4.q;
    public volatile mo6 c = mo6.q;

    public no6(pp6 pp6Var) {
        this.a = pp6Var;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00fc A[LOOP:0: B:44:0x00fa->B:45:0x00fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x022b  */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x022b, please report this as an issue */
    @Override // defpackage.a67
    public final obd a(dzc dzcVar) throws Exception {
        boolean z;
        String str;
        Long lValueOf;
        int size;
        int i;
        Long lValueOf2;
        mo6 mo6Var = this.c;
        bad badVar = dzcVar.e;
        if (mo6Var == mo6.q) {
            return dzcVar.b(badVar);
        }
        boolean z2 = true;
        boolean z3 = mo6Var == mo6.u;
        if (!z3 && mo6Var != mo6.t) {
            z2 = false;
        }
        ead eadVar = badVar.d;
        b05 b05Var = dzcVar.d;
        vyc vycVarC = b05Var != null ? b05Var.c() : null;
        StringBuilder sb = new StringBuilder("--> ");
        sb.append(badVar.b);
        sb.append(' ');
        br6 br6Var = badVar.a;
        br6Var.getClass();
        sb.append(br6Var.h);
        String str2 = " ";
        sb.append(vycVarC != null ? " " + vycVarC.g : "");
        String string = sb.toString();
        if (!z2 && eadVar != null) {
            string = string + " (" + eadVar.a() + "-byte body)";
        }
        this.a.t(string);
        if (z2) {
            pa6 pa6Var = badVar.c;
            if (eadVar != null) {
                xh9 xh9VarB = eadVar.b();
                z = z3;
                if (xh9VarB != null && pa6Var.b("Content-Type") == null) {
                    this.a.t("Content-Type: " + xh9VarB);
                }
                if (eadVar.a() != -1 && pa6Var.b("Content-Length") == null) {
                    this.a.t("Content-Length: " + eadVar.a());
                }
                size = pa6Var.size();
                for (i = 0; i < size; i++) {
                    b(pa6Var, i);
                }
                if (z || eadVar == null) {
                    this.a.t("--> END " + badVar.b);
                } else {
                    String strB = badVar.c.b("Content-Encoding");
                    if (strB != null && !strB.equalsIgnoreCase("identity") && !strB.equalsIgnoreCase("gzip")) {
                        this.a.t(tb2.q(new StringBuilder("--> END "), badVar.b, " (encoded body omitted)"));
                    } else if (eadVar.c()) {
                        this.a.t(tb2.q(new StringBuilder("--> END "), badVar.b, " (duplex request body omitted)"));
                    } else if (eadVar.d()) {
                        this.a.t(tb2.q(new StringBuilder("--> END "), badVar.b, " (one-shot body omitted)"));
                    } else {
                        dp1 dp1Var = new dp1();
                        eadVar.e(dp1Var);
                        if ("gzip".equalsIgnoreCase(pa6Var.b("Content-Encoding"))) {
                            lValueOf2 = Long.valueOf(dp1Var.t);
                            k66 k66Var = new k66(dp1Var);
                            try {
                                dp1Var = new dp1();
                                dp1Var.i0(k66Var);
                                k66Var.close();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    nal.g(k66Var, th);
                                    throw th2;
                                }
                            }
                        } else {
                            lValueOf2 = null;
                        }
                        Charset charsetP = e77.p(eadVar.b());
                        this.a.t("");
                        boolean zU = cs4.U(dp1Var);
                        pp6 pp6Var = this.a;
                        if (!zU) {
                            pp6Var.t("--> END " + badVar.b + " (binary " + eadVar.a() + "-byte body omitted)");
                        } else if (lValueOf2 != null) {
                            pp6Var.t("--> END " + badVar.b + " (" + dp1Var.t + "-byte, " + lValueOf2.longValue() + "-gzipped-byte body)");
                        } else {
                            charsetP.getClass();
                            pp6Var.t(dp1Var.M(dp1Var.t, charsetP));
                            this.a.t("--> END " + badVar.b + " (" + eadVar.a() + "-byte body)");
                        }
                    }
                }
            } else {
                z = z3;
                z2 = z2;
                str2 = " ";
            }
            size = pa6Var.size();
            while (i < size) {
                b(pa6Var, i);
            }
            if (z) {
                this.a.t("--> END " + badVar.b);
            } else {
                this.a.t("--> END " + badVar.b);
            }
        } else {
            z = z3;
            z2 = z2;
            str2 = " ";
        }
        long jNanoTime = System.nanoTime();
        try {
            obd obdVarB = dzcVar.b(badVar);
            long jNanoTime2 = (System.nanoTime() - jNanoTime) / 1000000;
            sbd sbdVar = obdVarB.y;
            sbdVar.getClass();
            long jC = sbdVar.c();
            String str3 = jC != -1 ? jC + "-byte" : "unknown-length";
            pp6 pp6Var2 = this.a;
            StringBuilder sb2 = new StringBuilder("<-- " + obdVarB.v);
            if (obdVarB.u.length() > 0) {
                str = str2;
                sb2.append(str + obdVarB.u);
            } else {
                str = str2;
            }
            StringBuilder sb3 = new StringBuilder(str);
            br6 br6Var2 = obdVarB.q.a;
            br6Var2.getClass();
            sb3.append(br6Var2.h);
            sb3.append(" (");
            sb3.append(jNanoTime2);
            sb3.append("ms");
            sb2.append(sb3.toString());
            if (!z2) {
                sb2.append(", " + str3 + " body");
            }
            sb2.append(")");
            pp6Var2.t(sb2.toString());
            if (z2) {
                pa6 pa6Var2 = obdVarB.x;
                int size2 = pa6Var2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    b(pa6Var2, i2);
                }
                if (z && eo6.a(obdVarB)) {
                    String strB2 = obdVarB.x.b("Content-Encoding");
                    if (strB2 != null && !strB2.equalsIgnoreCase("identity") && !strB2.equalsIgnoreCase("gzip")) {
                        this.a.t("<-- END HTTP (encoded body omitted)");
                        return obdVarB;
                    }
                    xh9 xh9VarG = obdVarB.y.g();
                    if (xh9VarG != null && xh9VarG.b.equals("text") && xh9VarG.c.equals("event-stream")) {
                        this.a.t("<-- END HTTP (streaming)");
                        return obdVarB;
                    }
                    if (sbdVar instanceof spi) {
                        this.a.t("<-- END HTTP (unreadable body)");
                        return obdVarB;
                    }
                    wp1 wp1VarY = sbdVar.Y();
                    wp1VarY.request(Long.MAX_VALUE);
                    long jNanoTime3 = (System.nanoTime() - jNanoTime) / 1000000;
                    dp1 dp1VarB = wp1VarY.b();
                    if ("gzip".equalsIgnoreCase(pa6Var2.b("Content-Encoding"))) {
                        lValueOf = Long.valueOf(dp1VarB.t);
                        k66 k66Var2 = new k66(dp1VarB.i());
                        try {
                            dp1VarB = new dp1();
                            dp1VarB.i0(k66Var2);
                            k66Var2.close();
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                nal.g(k66Var2, th3);
                                throw th4;
                            }
                        }
                    } else {
                        lValueOf = null;
                    }
                    Charset charsetP2 = e77.p(sbdVar.g());
                    if (!cs4.U(dp1VarB)) {
                        this.a.t("");
                        this.a.t(cg5.q(bjb.u(jNanoTime3, "<-- END HTTP (", "ms, binary "), dp1VarB.t, "-byte body omitted)"));
                        return obdVarB;
                    }
                    if (jC != 0) {
                        this.a.t("");
                        pp6 pp6Var3 = this.a;
                        dp1 dp1VarI = dp1VarB.i();
                        charsetP2.getClass();
                        pp6Var3.t(dp1VarI.M(dp1VarI.t, charsetP2));
                    }
                    pp6 pp6Var4 = this.a;
                    StringBuilder sb4 = new StringBuilder(cg5.q(bjb.u(jNanoTime3, "<-- END HTTP (", "ms, "), dp1VarB.t, "-byte"));
                    if (lValueOf != null) {
                        sb4.append(", " + lValueOf.longValue() + "-gzipped-byte");
                    }
                    sb4.append(" body)");
                    pp6Var4.t(sb4.toString());
                    return obdVarB;
                }
                this.a.t("<-- END HTTP");
            }
            return obdVarB;
        } catch (Exception e) {
            long jNanoTime4 = (System.nanoTime() - jNanoTime) / 1000000;
            StringBuilder sb5 = new StringBuilder(str2);
            br6 br6Var3 = badVar.a;
            br6Var3.getClass();
            sb5.append(br6Var3.h);
            sb5.append(" (");
            sb5.append(jNanoTime4);
            sb5.append("ms)");
            this.a.t(("<-- HTTP FAILED: " + e + '.').concat(sb5.toString()));
            throw e;
        }
    }

    public final void b(pa6 pa6Var, int i) {
        this.a.t(tb2.q(new StringBuilder(i53.l(pa6Var, i)), ": ", this.b.contains(i53.l(pa6Var, i)) ? "██" : i53.n(pa6Var, i)));
    }

    public final void c(String str) {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        comparator.getClass();
        TreeSet treeSet = new TreeSet(comparator);
        vl2.x0(treeSet, this.b);
        treeSet.add(str);
        this.b = treeSet;
    }
}
