package defpackage;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class fu1 {
    public static final String k;
    public static final String l;
    public final br6 a;
    public final pa6 b;
    public final String c;
    public final dgc d;
    public final int e;
    public final String f;
    public final pa6 g;
    public final i76 h;
    public final long i;
    public final long j;

    static {
        yib yibVar = yib.a;
        yib.a.getClass();
        k = "OkHttp-Sent-Millis";
        yib.a.getClass();
        l = "OkHttp-Received-Millis";
    }

    public fu1(l1g l1gVar) throws IOException {
        br6 br6VarA;
        ceh cehVarC;
        l1gVar.getClass();
        try {
            qyc qycVar = new qyc(l1gVar);
            String strZ = qycVar.z(Long.MAX_VALUE);
            try {
                ar6 ar6Var = new ar6();
                ar6Var.c(null, strZ);
                br6VarA = ar6Var.a();
            } catch (IllegalArgumentException unused) {
                br6VarA = null;
            }
            if (br6VarA == null) {
                IOException iOException = new IOException("Cache corruption for ".concat(strZ));
                yib yibVar = yib.a;
                yib.a.j(5, "cache corruption", iOException);
                throw iOException;
            }
            this.a = br6VarA;
            this.c = qycVar.z(Long.MAX_VALUE);
            na6 na6Var = new na6();
            int iA0 = ayc.a0(qycVar);
            for (int i = 0; i < iA0; i++) {
                na6Var.a(qycVar.z(Long.MAX_VALUE));
            }
            this.b = i53.k(na6Var);
            px6 px6VarY = e9e.y(qycVar.z(Long.MAX_VALUE));
            this.d = (dgc) px6VarY.c;
            this.e = px6VarY.b;
            this.f = (String) px6VarY.d;
            na6 na6Var2 = new na6();
            int iA1 = ayc.a0(qycVar);
            for (int i2 = 0; i2 < iA1; i2++) {
                na6Var2.a(qycVar.z(Long.MAX_VALUE));
            }
            String str = k;
            String strB = na6Var2.b(str);
            String str2 = l;
            String strB2 = na6Var2.b(str2);
            na6Var2.c(str);
            na6Var2.c(str2);
            this.i = strB != null ? Long.parseLong(strB) : 0L;
            this.j = strB2 != null ? Long.parseLong(strB2) : 0L;
            this.g = i53.k(na6Var2);
            if (this.a.f()) {
                String strZ2 = qycVar.z(Long.MAX_VALUE);
                if (strZ2.length() > 0) {
                    throw new IOException("expected \"\" but was \"" + strZ2 + '\"');
                }
                cg2 cg2VarK = cg2.b.k(qycVar.z(Long.MAX_VALUE));
                List listA = a(qycVar);
                List listA2 = a(qycVar);
                if (qycVar.t()) {
                    cehVarC = ceh.y;
                } else {
                    uug uugVar = ceh.t;
                    String strZ3 = qycVar.z(Long.MAX_VALUE);
                    uugVar.getClass();
                    cehVarC = uug.c(strZ3);
                }
                this.h = new i76(cehVarC, cg2VarK, ohk.i(listA2), new h76(ohk.i(listA), (byte) 0));
            } else {
                this.h = null;
            }
            l1gVar.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                nal.g(l1gVar, th);
                throw th2;
            }
        }
    }

    public static List a(qyc qycVar) throws IOException {
        int iA0 = ayc.a0(qycVar);
        if (iA0 == -1) {
            return mp4.q;
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            ArrayList arrayList = new ArrayList(iA0);
            for (int i = 0; i < iA0; i++) {
                String strZ = qycVar.z(Long.MAX_VALUE);
                dp1 dp1Var = new dp1();
                xt1 xt1Var = xt1.v;
                xt1 xt1VarH = pp6.h(strZ);
                if (xt1VarH == null) {
                    throw new IOException("Corrupt certificate in cache entry");
                }
                dp1Var.h0(xt1VarH);
                arrayList.add(certificateFactory.generateCertificate(new bp1(dp1Var, (byte) 0)));
            }
            return arrayList;
        } catch (CertificateException e) {
            w46.k(e.getMessage());
            return null;
        }
    }

    public static void b(pyc pycVar, List list) throws IOException {
        try {
            pycVar.b0(list.size());
            pycVar.writeByte(10);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                byte[] encoded = ((Certificate) it.next()).getEncoded();
                xt1 xt1Var = xt1.v;
                encoded.getClass();
                pycVar.I(pp6.v(encoded).a());
                pycVar.writeByte(10);
            }
        } catch (CertificateEncodingException e) {
            w46.k(e.getMessage());
        }
    }

    public final void c(bc4 bc4Var) {
        i76 i76Var;
        br6 br6Var = this.a;
        pa6 pa6Var = this.g;
        pa6 pa6Var2 = this.b;
        pyc pycVar = new pyc(bc4Var.g(0));
        try {
            pycVar.I(br6Var.h);
            pycVar.writeByte(10);
            pycVar.I(this.c);
            pycVar.writeByte(10);
            pycVar.b0(pa6Var2.size());
            pycVar.writeByte(10);
            int size = pa6Var2.size();
            for (int i = 0; i < size; i++) {
                pycVar.I(i53.l(pa6Var2, i));
                pycVar.I(": ");
                pycVar.I(i53.n(pa6Var2, i));
                pycVar.writeByte(10);
            }
            dgc dgcVar = this.d;
            int i2 = this.e;
            String str = this.f;
            dgcVar.getClass();
            str.getClass();
            StringBuilder sb = new StringBuilder();
            if (dgcVar == dgc.u) {
                sb.append("HTTP/1.0");
            } else {
                sb.append("HTTP/1.1");
            }
            sb.append(' ');
            sb.append(i2);
            sb.append(' ');
            sb.append(str);
            pycVar.I(sb.toString());
            pycVar.writeByte(10);
            pycVar.b0(pa6Var.size() + 2);
            pycVar.writeByte(10);
            int size2 = pa6Var.size();
            for (int i3 = 0; i3 < size2; i3++) {
                pycVar.I(i53.l(pa6Var, i3));
                pycVar.I(": ");
                pycVar.I(i53.n(pa6Var, i3));
                pycVar.writeByte(10);
            }
            pycVar.I(k);
            pycVar.I(": ");
            pycVar.b0(this.i);
            pycVar.writeByte(10);
            pycVar.I(l);
            pycVar.I(": ");
            pycVar.b0(this.j);
            pycVar.writeByte(10);
            if (br6Var.f() && (i76Var = this.h) != null) {
                pycVar.writeByte(10);
                pycVar.I(i76Var.b.a);
                pycVar.writeByte(10);
                b(pycVar, i76Var.a());
                b(pycVar, i76Var.c);
                pycVar.I(i76Var.a.q);
                pycVar.writeByte(10);
            }
            pycVar.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                nal.g(pycVar, th);
                throw th2;
            }
        }
    }

    public fu1(obd obdVar) {
        pa6 pa6Var;
        bad badVar = obdVar.q;
        this.a = badVar.a;
        obd obdVar2 = obdVar.A;
        obdVar2.getClass();
        pa6 pa6Var2 = obdVar2.q.c;
        pa6 pa6Var3 = obdVar.x;
        Set setP0 = ayc.p0(pa6Var3);
        if (setP0.isEmpty()) {
            pa6Var = pa6.t;
        } else {
            ArrayList arrayList = new ArrayList(20);
            int size = pa6Var2.size();
            for (int i = 0; i < size; i++) {
                String strL = i53.l(pa6Var2, i);
                if (setP0.contains(strL)) {
                    String strN = i53.n(pa6Var2, i);
                    i53.w(strL);
                    i53.x(strN, strL);
                    arrayList.add(strL);
                    arrayList.add(xcg.y1(strN).toString());
                }
            }
            pa6Var = new pa6((String[]) arrayList.toArray(new String[0]));
        }
        this.b = pa6Var;
        this.c = badVar.b;
        this.d = obdVar.t;
        this.e = obdVar.v;
        this.f = obdVar.u;
        this.g = pa6Var3;
        this.h = obdVar.w;
        this.i = obdVar.D;
        this.j = obdVar.E;
    }
}
