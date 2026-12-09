package defpackage;

import j$.util.DesugarTimeZone;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class ohk {
    public static final TimeZone a;
    public static final String b;

    static {
        TimeZone timeZone = DesugarTimeZone.getTimeZone("GMT");
        timeZone.getClass();
        a = timeZone;
        b = xcg.h1(xcg.f1(hna.class.getName(), "okhttp3."), "Client");
    }

    public static final boolean a(br6 br6Var, br6 br6Var2) {
        br6Var.getClass();
        return e77.i(br6Var.d, br6Var2.d) && br6Var.e == br6Var2.e && e77.i(br6Var.a, br6Var2.a);
    }

    public static final int b(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        if (j < 0) {
            ds.r("timeout < 0");
            return 0;
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            ds.i("timeout too large");
            return 0;
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        ds.i("timeout too small");
        return 0;
    }

    public static final void c(Socket socket) {
        socket.getClass();
        try {
            socket.close();
        } catch (AssertionError e) {
            throw e;
        } catch (RuntimeException e2) {
            if (!e77.i(e2.getMessage(), "bio == null")) {
                throw e2;
            }
        } catch (Exception unused) {
        }
    }

    public static final String d(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final long e(obd obdVar) {
        String strB = obdVar.x.b("Content-Length");
        if (strB == null) {
            return -1L;
        }
        byte[] bArr = mhk.a;
        try {
            return Long.parseLong(strB);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final boolean f(l1g l1gVar, int i) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        long jNanoTime = System.nanoTime();
        long jC = l1gVar.d().e() ? l1gVar.d().c() - jNanoTime : Long.MAX_VALUE;
        l1gVar.d().d(Math.min(jC, timeUnit.toNanos(i)) + jNanoTime);
        try {
            dp1 dp1Var = new dp1();
            while (l1gVar.F(dp1Var, 8192L) != -1) {
                dp1Var.c();
            }
            if (jC == Long.MAX_VALUE) {
                l1gVar.d().a();
                return true;
            }
            l1gVar.d().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                l1gVar.d().a();
                return false;
            }
            l1gVar.d().d(jNanoTime + jC);
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                l1gVar.d().a();
            } else {
                l1gVar.d().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final pa6 g(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ga6 ga6Var = (ga6) it.next();
            xt1 xt1Var = ga6Var.a;
            xt1 xt1Var2 = ga6Var.b;
            String strS = xt1Var.s();
            String strS2 = xt1Var2.s();
            arrayList.add(strS);
            arrayList.add(xcg.y1(strS2).toString());
        }
        return new pa6((String[]) arrayList.toArray(new String[0]));
    }

    public static final String h(br6 br6Var, boolean z) {
        int i;
        br6Var.getClass();
        int i2 = br6Var.e;
        String strH = br6Var.d;
        if (xcg.K0(strH, ":", false)) {
            strH = bjb.h(']', "[", strH);
        }
        if (!z) {
            String str = br6Var.a;
            str.getClass();
            if (str.equals("http")) {
                i = 80;
            } else {
                i = str.equals("https") ? 443 : -1;
            }
            if (i2 == i) {
                return strH;
            }
        }
        return strH + ':' + i2;
    }

    public static final List i(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return mp4.q;
        }
        if (list.size() == 1) {
            List listSingletonList = Collections.singletonList(list.get(0));
            listSingletonList.getClass();
            return listSingletonList;
        }
        Object[] array = list.toArray();
        array.getClass();
        List listAsList = Arrays.asList(array);
        listAsList.getClass();
        List listUnmodifiableList = Collections.unmodifiableList(listAsList);
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final List j(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return mp4.q;
        }
        if (objArr.length == 1) {
            List listSingletonList = Collections.singletonList(objArr[0]);
            listSingletonList.getClass();
            return listSingletonList;
        }
        List listUnmodifiableList = Collections.unmodifiableList(ze0.r0((Object[]) objArr.clone()));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }
}
