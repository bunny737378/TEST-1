package defpackage;

import android.graphics.Color;
import android.util.Log;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class bm2 implements lgc, q3b, igc {
    public static final uoa y = new uoa(3);
    public final /* synthetic */ byte q;
    public Object t;
    public Object u;
    public Object v;
    public Object w;
    public Object x;

    public bm2(b40 b40Var, t5h t5hVar, List list, w04 w04Var, fn5 fn5Var, boolean z, pd8 pd8Var) {
        int i;
        b40 b40Var2 = b40Var;
        t5h t5hVar2 = t5hVar;
        byte b = 9;
        this.q = (byte) 9;
        this.t = b40Var2;
        this.u = list;
        byte b2 = 14;
        ok5 ok5Var = new ok5(this, b2);
        ip7 ip7Var = ip7.u;
        this.w = e77.H(ip7Var, ok5Var);
        this.x = e77.H(ip7Var, new qs7(this, (byte) 3));
        t3b t3bVar = t5hVar2.b;
        b40 b40Var3 = c40.a;
        ArrayList arrayList = b40Var2.v;
        String str = b40Var2.t;
        mp4 mp4Var = mp4.q;
        List listN1 = arrayList != null ? ql2.n1(arrayList, new pk5(b)) : mp4Var;
        ArrayList arrayList2 = new ArrayList();
        je0 je0Var = new je0();
        int size = listN1.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < size) {
            a40 a40Var = (a40) listN1.get(i3);
            a40 a40VarA = a40.a(a40Var, t3bVar.a((t3b) a40Var.a), i2, i2, b2);
            Object obj = a40VarA.a;
            int i5 = a40VarA.c;
            int i6 = a40VarA.b;
            while (i4 < i6) {
                if (je0Var.isEmpty()) {
                    arrayList2.add(new a40(i4, i6, t3bVar));
                    i4 = i6;
                    break;
                }
                a40 a40Var2 = (a40) je0Var.last();
                listN1 = listN1;
                int i7 = a40Var2.c;
                mp4Var = mp4Var;
                Object obj2 = a40Var2.a;
                if (i6 < i7) {
                    arrayList2.add(new a40(i4, i6, obj2));
                    i4 = i6;
                } else {
                    int i8 = size;
                    arrayList2.add(new a40(i4, i7, obj2));
                    i4 = a40Var2.c;
                    while (!je0Var.isEmpty() && i4 == ((a40) je0Var.last()).c) {
                        je0Var.removeLast();
                    }
                    size = i8;
                }
            }
            a40 a40Var3 = (a40) je0Var.p();
            if (a40Var3 != null) {
                int i9 = a40Var3.c;
                Object obj3 = a40Var3.a;
                int i10 = a40Var3.b;
                if (i10 == i6 && i9 == i5) {
                    je0Var.removeLast();
                    je0Var.addLast(new a40(i6, i5, ((t3b) obj3).a((t3b) obj)));
                } else if (i10 == i9) {
                    arrayList2.add(new a40(i10, i9, obj3));
                    je0Var.removeLast();
                    je0Var.addLast(new a40(i6, i5, obj));
                } else {
                    if (i9 < i5) {
                        vbd.q();
                        throw null;
                    }
                    je0Var.addLast(new a40(i6, i5, ((t3b) obj3).a((t3b) obj)));
                }
            } else {
                je0Var.addLast(new a40(i6, i5, obj));
            }
            i3++;
            listN1 = listN1;
            mp4Var = mp4Var;
            size = size;
            b2 = 14;
            i2 = 0;
        }
        mp4 mp4Var2 = mp4Var;
        while (i4 <= str.length() && !je0Var.isEmpty()) {
            a40 a40Var4 = (a40) je0Var.last();
            Object obj4 = a40Var4.a;
            int i11 = a40Var4.c;
            arrayList2.add(new a40(i4, i11, obj4));
            while (!je0Var.isEmpty() && i11 == ((a40) je0Var.last()).c) {
                je0Var.removeLast();
            }
            i4 = i11;
        }
        if (i4 < str.length()) {
            arrayList2.add(new a40(i4, str.length(), t3bVar));
        }
        if (arrayList2.isEmpty()) {
            i = 0;
            arrayList2.add(new a40(0, 0, t3bVar));
        } else {
            i = 0;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size2 = arrayList2.size();
        int i12 = i;
        while (i12 < size2) {
            a40 a40Var5 = (a40) arrayList2.get(i12);
            int i13 = a40Var5.b;
            int i14 = a40Var5.c;
            String strSubstring = i13 != i14 ? str.substring(i13, i14) : "";
            List listA = c40.a(b40Var2, i13, i14, new n3((byte) 12));
            b40 b40Var4 = new b40(strSubstring, listA == null ? mp4Var2 : listA);
            t3b t3bVar2 = (t3b) a40Var5.a;
            if (t3bVar2.c == 0) {
                t3bVar2 = new t3b(t3bVar2.b, t3bVar.c, t3bVar2.d, t3bVar2.e, t3bVar2.f, t3bVar2.g, t3bVar2.h, t3bVar2.i, t3bVar2.j);
            }
            t5h t5hVar3 = new t5h(t5hVar2.a, t3bVar.a(t3bVar2));
            List list2 = b40Var4.q;
            List list3 = list2 == null ? mp4Var2 : list2;
            List list4 = (List) this.u;
            ArrayList arrayList4 = new ArrayList(list4.size());
            int size3 = list4.size();
            int i15 = 0;
            while (i15 < size3) {
                a40 a40Var6 = (a40) list4.get(i15);
                int i16 = a40Var6.b;
                t3b t3bVar3 = t3bVar;
                int i17 = a40Var6.c;
                if (c40.b(i13, i14, i16, i17)) {
                    if (i13 > i16 || i17 > i14) {
                        k17.a("placeholder can not overlap with paragraph.");
                    }
                    arrayList4.add(new a40(i16 - i13, i17 - i13, a40Var6.a));
                }
                i15++;
                list4 = list4;
                t3bVar = t3bVar3;
            }
            arrayList3.add(new p3b(new dw(strSubstring, t5hVar3, list3, arrayList4, fn5Var, pd8Var, w04Var, z), i13, i14));
            i12++;
            b40Var2 = b40Var;
            t5hVar2 = t5hVar;
            arrayList2 = arrayList2;
            str = str;
        }
        this.v = arrayList3;
    }

    public static void m(int i, int i2, int i3, int[] iArr) {
        if (i == -2) {
            while (i2 <= i3) {
                int i4 = iArr[i2];
                iArr[i2] = (((i4 >> 5) & 31) << 10) | (((i4 >> 10) & 31) << 5) | (i4 & 31);
                i2++;
            }
            return;
        }
        if (i == -1) {
            while (i2 <= i3) {
                int i5 = iArr[i2];
                iArr[i2] = ((i5 & 31) << 10) | (((i5 >> 5) & 31) << 5) | ((i5 >> 10) & 31);
                i2++;
            }
        }
    }

    public static int n(int i, int i2, int i3) {
        return (i3 > i2 ? i << (i3 - i2) : i >> (i2 - i3)) & ((1 << i3) - 1);
    }

    public static final void u(wag wagVar, wag wagVar2, ArrayList arrayList, bm2 bm2Var, String str, boolean z, boolean z2, yh1 yh1Var, yh1 yh1Var2) {
        if (wagVar.equals(wagVar2)) {
            if (!arrayList.isEmpty()) {
                Log.e("[Purchases] - ERROR", String.format("Error syncing purchases. Error: %s", Arrays.copyOf(new Object[]{arrayList}, 1)));
                yh1Var2.j(ql2.K0(arrayList));
            } else {
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    q8k.i(se8Var, new StringBuilder("[Purchases] - "), "Synced purchases successfully");
                }
                ((am3) bm2Var.v).d(str, ou1.CACHED_OR_FETCHED, z, z2, false, new j27((Object) yh1Var, (Object) yh1Var2, (byte) 27));
            }
        }
    }

    public final void a(az azVar, kg2 kg2Var) {
        ((ArrayList) this.t).add(new k3b(azVar, kg2Var));
    }

    public final void b(la5 la5Var, kg2 kg2Var) {
        ((ArrayList) this.w).add(new tt(la5Var, kg2Var, (byte) 7));
    }

    public final hy1 c(mu0 mu0Var, et5 et5Var) {
        int i;
        int i2;
        int i3;
        m1d m1dVar = new m1d();
        m1dVar.q = -1;
        synchronized (this.t) {
            Throwable th = (Throwable) this.u;
            if (th != null) {
                mu0Var.b(th);
                return g.C;
            }
            vk0 vk0Var = (vk0) this.v;
            do {
                i = vk0Var.get();
                i2 = i + 1;
            } while (!vk0Var.compareAndSet(i, i2));
            byte b = 1;
            boolean z = (134217727 & i2) == 1;
            m1dVar.q = (i2 >>> 27) & 15;
            ((p3a) this.w).b(mu0Var);
            if (z) {
                try {
                    et5Var.b();
                } catch (Throwable th2) {
                    synchronized (this.t) {
                        if (((Throwable) this.u) == null) {
                            this.u = th2;
                            p3a p3aVar = (p3a) this.w;
                            Object[] objArr = p3aVar.a;
                            int i4 = p3aVar.b;
                            for (int i5 = 0; i5 < i4; i5++) {
                                ((mu0) objArr[i5]).b(th2);
                            }
                            ((p3a) this.w).e();
                            vk0 vk0Var2 = (vk0) this.v;
                            do {
                                i3 = vk0Var2.get();
                            } while (!vk0Var2.compareAndSet(i3, ((((i3 >>> 27) & 15) + 1) & 15) << 27));
                        }
                    }
                }
            }
            return new jpa(new ma0(mu0Var, this, m1dVar, b));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object d(la3 la3Var) {
        go3 go3Var;
        mp3 mp3Var = (mp3) this.x;
        if (la3Var instanceof go3) {
            go3Var = (go3) la3Var;
            int i = go3Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                go3Var.x = i - Integer.MIN_VALUE;
            } else {
                go3Var = new go3(this, la3Var);
            }
        } else {
            go3Var = new go3(this, la3Var);
        }
        Object obj = go3Var.v;
        int i2 = go3Var.x;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
            return woi.a;
        }
        d26.N(obj);
        go3Var.x = 1;
        obj = null;
        yb3 yb3Var = (yb3) this.v;
        vt vtVar = new vt(mp3Var, (mfc) obj, this, (ja3) null);
        go3Var.x = 2;
        Object objT = i53.T(yb3Var, vtVar, go3Var);
        jc3 jc3Var = jc3.q;
        if (objT == jc3Var) {
            return jc3Var;
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:139:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ea  */
    public final Object e(qo6 qo6Var, String str, gt5 gt5Var, ut5 ut5Var, ja3 ja3Var) {
        int i;
        ArrayList arrayList;
        int i2;
        u47 u47VarB;
        ArrayList arrayList2;
        int i3;
        Object obj;
        int i4;
        kad kadVar = new kad((ha7) this.v, (o83) this.x);
        gt5Var.j(kadVar);
        String str2 = (String) this.u;
        ArrayList arrayList3 = kadVar.c;
        int size = arrayList3.size();
        String strB0 = str;
        int i5 = 0;
        while (true) {
            int i6 = 2;
            if (i5 >= size) {
                z1d z1dVar = tsi.a;
                int length = strB0.length() - 1;
                boolean z = false;
                int i7 = 0;
                while (i7 <= length) {
                    char cCharAt = strB0.charAt(!z ? i7 : length);
                    boolean z2 = cCharAt == ' ' || tsi.d(cCharAt);
                    if (z) {
                        if (!z2) {
                            break;
                        }
                        length--;
                    } else if (z2) {
                        i7++;
                    } else {
                        z = true;
                    }
                }
                String string = strB0.subSequence(i7, length + 1).toString();
                ol8 ol8VarA = tsi.c.a(0, string);
                boolean z3 = (ol8VarA == null || (u47VarB = ol8VarA.b()) == null || u47VarB.q != 0) ? false : true;
                String str3 = z3 ? string : str2;
                int i8 = 4;
                int iT0 = xcg.T0(str3, '/', xcg.U0(str3, "://", 0, false, 6) + 3, 4);
                int i9 = -1;
                if (iT0 == -1) {
                    iT0 = str3.length();
                }
                if (z3) {
                    string = string.substring(iT0);
                }
                String strT1 = xcg.t1(xcg.t1(str2.substring(iT0), '?'), '#');
                if (z3) {
                    arrayList = bn1.R("");
                    i = 0;
                } else {
                    i = 0;
                    arrayList = new ArrayList(xcg.l1(xcg.f1(strT1, "/"), new char[]{'/'}, 6));
                }
                int iW0 = xcg.W0(string, new char[]{'?', '#'}, i, 6);
                if (iW0 == -1) {
                    iW0 = string.length();
                }
                String strSubstring = string.substring(i, iW0);
                if (strSubstring.length() != 0) {
                    if (strSubstring.charAt(i) == '/' || strSubstring.charAt(i) == '\\') {
                        arrayList.clear();
                        arrayList.add("");
                        i2 = 1;
                    } else {
                        arrayList.set(arrayList.size() - 1, "");
                        i2 = 0;
                    }
                    while (i2 < strSubstring.length()) {
                        int iW1 = xcg.W0(strSubstring, new char[]{'/', '\\'}, i2, i8);
                        if (iW1 == i9) {
                            iW1 = strSubstring.length();
                        }
                        String strA = tsi.a(strSubstring.substring(i2, iW1), " \"<>^`{}|/\\?#", (i8 & 2) == 0, (i8 & 4) == 0);
                        boolean z4 = iW1 < strSubstring.length();
                        if (!strA.equals(".") && !strA.equalsIgnoreCase("%2e")) {
                            if (!strA.equals("..")) {
                                Set setF1 = ze0.f1(new String[]{"%2e.", ".%2e", "%2e%2e"});
                                String lowerCase = strA.toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                                if (!setF1.contains(lowerCase)) {
                                    if (((CharSequence) arrayList.get(arrayList.size() - 1)).length() == 0) {
                                        arrayList.set(arrayList.size() - 1, strA);
                                    } else {
                                        arrayList.add(strA);
                                    }
                                    if (z4) {
                                        arrayList.add("");
                                    }
                                } else if (((String) arrayList.remove(arrayList.size() - 1)).length() == 0 || arrayList.isEmpty()) {
                                    arrayList.add("");
                                } else {
                                    arrayList.set(arrayList.size() - 1, "");
                                }
                            } else if (((String) arrayList.remove(arrayList.size() - 1)).length() == 0) {
                                arrayList.add("");
                            } else {
                                arrayList.add("");
                            }
                        }
                        if (iW1 < strSubstring.length()) {
                            iW1++;
                        }
                        i2 = iW1;
                        i8 = 4;
                        i9 = -1;
                    }
                }
                String strSubstring2 = string.substring(iW0);
                if (!xcg.p1(strSubstring2, '?')) {
                    strSubstring2 = null;
                }
                String strA2 = strSubstring2 != null ? tsi.a(xcg.t1(xcg.M0(1, strSubstring2), '#'), " \"'<>#", true, true) : null;
                String strN = cg5.n(str3.substring(0, iT0), "/", ql2.R0(arrayList, "/", null, null, null, 62), strA2 != null ? "?".concat(strA2) : "");
                ArrayList arrayList4 = kadVar.d;
                if (!arrayList4.isEmpty()) {
                    strN = lra.p(strN, xcg.L0(strN, '?') ? "&" : "?", ql2.R0(arrayList4, "&", null, null, null, 62));
                }
                return i53.T(xc4.a, new a60(this, qo6Var, tsi.b.g(strN, "%25"), kadVar, ut5Var, null, (byte) 0), ja3Var);
            }
            Object obj2 = arrayList3.get(i5);
            i5++;
            iji ijiVar = (iji) obj2;
            String str4 = (String) ijiVar.q;
            String str5 = (String) ijiVar.t;
            boolean zBooleanValue = ((Boolean) ijiVar.u).booleanValue();
            z1d z1dVar2 = tsi.a;
            str4.getClass();
            str5.getClass();
            String str6 = "{" + str4 + "}";
            StringBuilder sb = new StringBuilder(str5.length());
            int i10 = 0;
            boolean z5 = false;
            while (i10 < str5.length()) {
                int i11 = (Character.isHighSurrogate(str5.charAt(i10)) && (i4 = i10 + 1) < str5.length() && Character.isLowSurrogate(str5.charAt(i4))) ? i6 : 1;
                int iCharAt = i11 == i6 ? (str5.charAt(i10 + 1) - 56320) + ((str5.charAt(i10) - 55296) << 10) + 65536 : str5.charAt(i10);
                ic icVar = ic.a;
                jc jcVar = jc.a;
                kc kcVar = kc.a;
                if (zBooleanValue && tsi.d(iCharAt)) {
                    arrayList2 = arrayList3;
                    i3 = size;
                    obj = kcVar;
                } else {
                    arrayList2 = arrayList3;
                    if (iCharAt < 32 || iCharAt >= 127) {
                        i3 = size;
                    } else {
                        i3 = size;
                        if (!xcg.L0(" \"<>^`{}|\\?#", (char) iCharAt) && (zBooleanValue || (iCharAt != 47 && iCharAt != 37))) {
                            obj = jcVar;
                        }
                    }
                    obj = icVar;
                }
                if (obj.equals(jcVar)) {
                    sb.append((CharSequence) str5, i10, i10 + i11);
                } else if (!obj.equals(kcVar)) {
                    if (obj instanceof lc) {
                        sb.append(((lc) obj).a);
                    } else {
                        if (!obj.equals(icVar)) {
                            qp3.c();
                            return null;
                        }
                        tsi.e(str5.substring(i10, i10 + i11), sb);
                    }
                }
                z5 = z5 || !obj.equals(jcVar);
                i10 += i11;
                arrayList3 = arrayList2;
                size = i3;
                i6 = 2;
            }
            ArrayList arrayList5 = arrayList3;
            int i12 = size;
            strB0 = edg.B0(strB0, str6, z5 ? sb.toString() : str5, false);
            if (tsi.a.e(strB0)) {
                ds.g("@Path parameters shouldn't perform path traversal ('.' or '..'): ".concat(str5));
                return null;
            }
            arrayList3 = arrayList5;
            size = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(qo6 qo6Var, String str, kad kadVar, ut5 ut5Var, la3 la3Var) throws Throwable {
        b60 b60Var;
        String strT0;
        if (la3Var instanceof b60) {
            b60Var = (b60) la3Var;
            int i = b60Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                b60Var.y = i - Integer.MIN_VALUE;
            } else {
                b60Var = new b60(this, la3Var);
            }
        } else {
            b60Var = new b60(this, la3Var);
        }
        Object objS = b60Var.w;
        int i2 = b60Var.y;
        try {
            if (i2 == 0) {
                d26.N(objS);
                jn6 jn6Var = (jn6) this.t;
                ip6 ip6Var = new ip6();
                nli nliVar = ip6Var.a;
                qo6Var.getClass();
                ip6Var.b = qo6Var;
                oli.c(nliVar, str);
                bf3.e0(nliVar, tsi.c(str));
                ArrayList arrayList = kadVar.g;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    k3b k3bVar = (k3b) obj;
                    ip6Var.c.i((String) k3bVar.q, (String) k3bVar.t);
                }
                yr1 yr1VarA = kadVar.a();
                if (yr1VarA != null) {
                    ip6Var.d = yr1VarA;
                    ip6Var.a(null);
                }
                pq6 pq6Var = new pq6(ip6Var, jn6Var);
                c60 c60Var = new c60(this, null);
                b60Var.v = ut5Var;
                b60Var.y = 1;
                objS = pq6Var.s(c60Var, b60Var);
                jc3 jc3Var = jc3.q;
                if (objS == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ut5Var = b60Var.v;
                d26.N(objS);
            }
            z50 z50Var = (z50) objS;
            ArrayList arrayList2 = z50Var.c;
            byte[] bArr = z50Var.e;
            ubd ubdVar = new ubd(arrayList2);
            Charset charset = z50Var.d;
            if (charset == null || charset.equals(g52.a)) {
                strT0 = edg.t0(bArr);
            } else {
                CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
                charsetDecoderNewDecoder.getClass();
                ep1 ep1Var = new ep1();
                ep1Var.y(bArr.length, bArr);
                strT0 = dq4.i(charsetDecoderNewDecoder, ep1Var);
            }
            String strF1 = xcg.f1(strT0, "\ufeff");
            int i4 = z50Var.a;
            if (200 > i4 || i4 >= 300) {
                return new pbd(i4, z50Var.b, ubdVar, null, new v1(strF1));
            }
            return (i4 == 204 || i4 == 205) ? new pbd(i4, z50Var.b, ubdVar, null, null) : new pbd(i4, z50Var.b, ubdVar, ut5Var.p(bArr, strF1), null);
        } catch (IOException e) {
            throw g60.a(e);
        } catch (x1d e2) {
            return new pbd(e2.q, e2.t, new ubd(e2.u), null, new v1(e2.v));
        }
    }

    public final void g(gt5 gt5Var) {
        int i;
        synchronized (this.t) {
            p3a p3aVar = (p3a) this.w;
            this.w = (p3a) this.x;
            this.x = p3aVar;
            vk0 vk0Var = (vk0) this.v;
            do {
                i = vk0Var.get();
            } while (!vk0Var.compareAndSet(i, ((((i >>> 27) & 15) + 1) & 15) << 27));
            int i2 = p3aVar.b;
            for (int i3 = 0; i3 < i2; i3++) {
                gt5Var.j(p3aVar.h(i3));
            }
            p3aVar.e();
        }
    }

    @Override // defpackage.kgc
    public final Object get() {
        switch (this.q) {
            case 7:
                return new by3((Executor) ((lgc) this.t).get(), (kl9) ((lgc) this.u).get(), (ai2) ((fsc) this.v).get(), (ijd) ((lgc) this.w).get(), (ijd) ((lgc) this.x).get());
            case 11:
                return new w4d((sah) ((igc) this.t).get(), (wd5) ((w25) this.u).q, (zc0) ((igc) this.v).get(), (x4d) ((igc) this.w).get(), (zfe) ((igc) this.x).get());
            default:
                return new sae((nd5) ((w25) this.t).q, (wd5) ((w25) this.u).q, (xbe) ((igc) this.v).get(), (zy4) ((igc) this.w).get(), (yb3) ((w25) this.x).q);
        }
    }

    public final boolean h() {
        ArrayList arrayList = (ArrayList) this.v;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((p3b) arrayList.get(i)).a.a()) {
                return true;
            }
        }
        return false;
    }

    public final float i() {
        return ((Number) ((zj7) this.x).getValue()).floatValue();
    }

    public final rgg j() {
        pgg pggVar = (pgg) this.w;
        if (!(pggVar instanceof pgg)) {
            pggVar = null;
        }
        if (pggVar != null) {
            return (rgg) pggVar.q.t;
        }
        return null;
    }

    public final void k(String str, String str2) {
        str2.getClass();
        na6 na6Var = (na6) this.v;
        na6Var.getClass();
        i53.w(str);
        i53.x(str2, str);
        na6Var.c(str);
        i53.j(na6Var, str, str2);
    }

    public final void l(String str, ead eadVar) {
        str.getClass();
        if (str.length() <= 0) {
            ds.i("method.isEmpty() == true");
            return;
        }
        if (eadVar == null) {
            if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("QUERY") || str.equals("REPORT")) {
                ds.g(lra.p("method ", str, " must have a request body."));
                return;
            }
        } else if (!ayc.V(str)) {
            ds.g(lra.p("method ", str, " must not have a request body."));
            return;
        }
        this.u = str;
        this.w = eadVar;
    }

    public final Object o(id7 id7Var, byte[] bArr, String str) {
        id7Var.getClass();
        bArr.getClass();
        str.getClass();
        if (e77.i(id7Var.e().a(), "kotlin.Unit")) {
            return woi.a;
        }
        if (((vk1) this.w) == vk1.t && bArr.length <= 64) {
            String string = xcg.y1(edg.t0(bArr)).toString();
            if (string.length() == 0 || string.equals("null") || string.equals("[]")) {
                return null;
            }
        }
        return ((ha7) this.v).b(id7Var, str);
    }

    public final List p(id7 id7Var, byte[] bArr, String str) {
        ha7 ha7Var = (ha7) this.v;
        id7Var.getClass();
        bArr.getClass();
        str.getClass();
        le0 le0Var = new le0(id7Var);
        if (((vk1) this.w) != vk1.u) {
            return (List) o(le0Var, bArr, str);
        }
        try {
            return (List) ha7Var.b(le0Var, str);
        } catch (o9e e) {
            try {
                Object objD = ha7Var.d(edg.t0(bArr));
                if (!(objD instanceof ja7)) {
                    throw e;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = ((Iterable) objD).iterator();
                int i = 0;
                while (true) {
                    Object objA = null;
                    if (!it.hasNext()) {
                        vc7 vc7Var = ef8.b;
                        leg.X0("StubSkippingList", null, tb2.q(cg5.s(i, ((ja7) objD).q.size(), "Skipped ", "/", " deleted-media stub(s) for List<"), id7Var.e().a(), ">"), false);
                        return arrayList;
                    }
                    wa7 wa7Var = (wa7) it.next();
                    try {
                        objA = ha7Var.a(id7Var, wa7Var);
                    } catch (IllegalArgumentException unused) {
                        if (!(wa7Var instanceof pb7)) {
                            throw e;
                        }
                        Iterator it2 = d9e.S(ze0.s0(new b9e[]{new lv7(wa7Var, (byte) 1), new fd5(ql2.C0(((pb7) wa7Var).q.values()), true, tw.u)}), new h1e((byte) 17)).iterator();
                        while (true) {
                            tf5 tf5Var = (tf5) it2;
                            if (!tf5Var.hasNext()) {
                                throw e;
                            }
                            Object obj = ((pb7) tf5Var.next()).get("ids");
                            pb7 pb7Var = obj instanceof pb7 ? (pb7) obj : null;
                            if (pb7Var != null && (pb7Var.get("trakt") instanceof mb7)) {
                                i++;
                                break;
                            }
                        }
                    }
                    if (objA != null) {
                        arrayList.add(objA);
                    }
                }
            } catch (o9e unused2) {
                throw e;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object q(la3 la3Var) throws Throwable {
        nid nidVar;
        v4a v4aVar;
        Throwable th;
        v4a v4aVar2;
        sv2 sv2Var = (sv2) this.u;
        if (la3Var instanceof nid) {
            nidVar = (nid) la3Var;
            int i = nidVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                nidVar.y = i - Integer.MIN_VALUE;
            } else {
                nidVar = new nid(this, la3Var);
            }
        } else {
            nidVar = new nid(this, la3Var);
        }
        Object obj = nidVar.w;
        int i2 = nidVar.y;
        woi woiVar = woi.a;
        Object obj2 = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                if (!(sv2Var.a0() instanceof qy6)) {
                    return woiVar;
                }
                v4aVar = (v4a) this.t;
                nidVar.v = v4aVar;
                nidVar.y = 1;
                if (v4aVar.c(nidVar) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                v4aVar2 = nidVar.v;
                try {
                    d26.N(obj);
                    sv2Var.g0(woiVar);
                    v4aVar2.g(null);
                    return woiVar;
                } catch (Throwable th2) {
                    th = th2;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            v4a v4aVar3 = nidVar.v;
            d26.N(obj);
            v4aVar = v4aVar3;
            if (!(sv2Var.a0() instanceof qy6)) {
                v4aVar.g(null);
                return woiVar;
            }
            nidVar.v = v4aVar;
            nidVar.y = 2;
            if (d(nidVar) != obj2) {
                v4aVar2 = v4aVar;
                sv2Var.g0(woiVar);
                v4aVar2.g(null);
                return woiVar;
            }
            return obj2;
        } catch (Throwable th3) {
            v4a v4aVar4 = v4aVar;
            th = th3;
            v4aVar2 = v4aVar4;
            v4aVar2.g(null);
            throw th;
        }
    }

    public final void r(gq0 gq0Var, shi shiVar) {
        rhi rhiVar = (rhi) this.x;
        pr0 pr0Var = (pr0) this.t;
        String str = (String) this.u;
        if (str == null) {
            vbd.s("Null transportName");
            return;
        }
        fgi fgiVar = (fgi) this.w;
        if (fgiVar == null) {
            vbd.s("Null transformer");
            return;
        }
        bq4 bq4Var = (bq4) this.v;
        by3 by3Var = rhiVar.c;
        pr0 pr0VarB = pr0Var.b(gq0Var.b);
        hq0 hq0Var = new hq0();
        hq0Var.i = new HashMap();
        hq0Var.g = Long.valueOf(rhiVar.a.c());
        hq0Var.h = Long.valueOf(rhiVar.b.c());
        hq0Var.a = str;
        hq0Var.f = new xp4(bq4Var, (byte[]) fgiVar.apply(gq0Var.a));
        hq0Var.d = null;
        by3Var.b.execute(new zx3((Object) by3Var, (Object) pr0VarB, (Object) shiVar, (Object) hq0Var.b(), (byte) 0));
    }

    public final void s(String str, Object obj) {
        str.getClass();
        ((LinkedHashMap) this.t).put(str, obj);
        n5g n5gVar = (n5g) ((LinkedHashMap) this.v).get(str);
        if (n5gVar != null) {
            n5gVar.j(obj);
        }
        n5g n5gVar2 = (n5g) ((LinkedHashMap) this.w).get(str);
        if (n5gVar2 != null) {
            n5gVar2.j(obj);
        }
    }

    public final boolean t(float[] fArr) {
        l3b[] l3bVarArr = (l3b[]) this.w;
        if (l3bVarArr != null && l3bVarArr.length > 0) {
            for (l3b l3bVar : l3bVarArr) {
                l3bVar.getClass();
                float f = fArr[2];
                if (f < 0.95f && f > 0.05f) {
                    float f2 = fArr[0];
                    if (f2 < 10.0f || f2 > 37.0f || fArr[1] > 0.82f) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void v(ujc ujcVar, Date date) {
        wjc wjcVar;
        m64 m64Var = (m64) this.x;
        if (m64Var != null) {
            Integer numValueOf = (ujcVar == null || (wjcVar = ujcVar.q) == null) ? null : Integer.valueOf(wjcVar.a());
            String strB = ujcVar != null ? ujcVar.q.b() : null;
            xw2 xw2Var = uk4.t;
            m64Var.c(e64.SYNC_PURCHASES_RESULT, zsk.F(jk8.S(new k3b("error_code", numValueOf), new k3b("error_message", strB), new k3b("response_time_millis", Long.valueOf(uk4.d(v7h.L(date, new Date())))))));
        }
    }

    public final void w(String str) {
        if (edg.E0(str, "ws:", true)) {
            str = "http:".concat(str.substring(3));
        } else if (edg.E0(str, "wss:", true)) {
            str = "https:".concat(str.substring(4));
        }
        ar6 ar6Var = new ar6();
        ar6Var.c(null, str);
        this.t = ar6Var.a();
    }

    public /* synthetic */ bm2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = obj5;
    }

    public /* synthetic */ bm2(boolean z) {
        this.q = (byte) 12;
    }

    public bm2(String str, String str2, Set set) {
        this.q = (byte) 4;
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.t = setUnmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.v = str;
        this.w = str2;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (!it.hasNext()) {
            this.u = Collections.unmodifiableSet(hashSet);
        } else {
            it.next().getClass();
            w46.o();
            throw null;
        }
    }

    public bm2(Map map) {
        this.q = (byte) 14;
        this.t = new LinkedHashMap(map);
        this.u = new LinkedHashMap();
        this.v = new LinkedHashMap();
        this.w = new LinkedHashMap();
        this.x = new iw2(this, (byte) 4);
    }

    public bm2(byte b) {
        this.q = b;
        switch (b) {
            case 12:
                this.x = xe8.N;
                this.u = "GET";
                this.v = new na6();
                break;
            case 16:
                this.t = new HashMap();
                this.u = new HashMap();
                this.v = new HashMap();
                this.w = new HashMap();
                this.x = new HashMap();
                break;
            default:
                this.t = new Object();
                this.v = new vk0(0);
                this.w = new p3a();
                this.x = new p3a();
                break;
        }
    }

    public bm2(up3 up3Var, u3d u3dVar) {
        this.q = (byte) 13;
        this.t = up3Var;
        this.u = new kgd();
        ArrayList arrayList = up3Var.e;
        this.v = arrayList;
        ql2.g1(arrayList, new lgd(new njc(this, (byte) 12)));
        Executor executor = up3Var.h;
        Executor executor2 = up3Var.i;
        executor.getClass();
        executor2.getClass();
        throw new zca(0);
    }

    public bm2(up3 up3Var, zgd zgdVar) {
        this.q = (byte) 13;
        qgg qggVar = up3Var.c;
        String str = up3Var.b;
        this.t = up3Var;
        this.u = zgdVar;
        this.v = up3Var.e;
        if (qggVar != null) {
            this.w = new pgg(new vgl(qggVar.m(new b05(up3Var.a, str, new xv2(this, zgdVar.a), false, false))));
            boolean z = up3Var.g == sgd.t;
            rgg rggVarJ = j();
            if (rggVarJ != null) {
                rggVarJ.setWriteAheadLoggingEnabled(z);
                return;
            }
            return;
        }
        ds.i("SQLiteManager was constructed with both null driver and open helper factory!");
        throw null;
    }

    public bm2(vg1 vg1Var, it6 it6Var, am3 am3Var, aca acaVar, m64 m64Var) {
        this.q = (byte) 18;
        it6Var.getClass();
        this.t = vg1Var;
        this.u = it6Var;
        this.v = am3Var;
        this.w = acaVar;
        this.x = m64Var;
    }

    public bm2(int[] iArr, l3b[] l3bVarArr) {
        am2 am2Var;
        this.q = (byte) 0;
        this.x = new float[3];
        this.w = l3bVarArr;
        int[] iArr2 = new int[32768];
        this.u = iArr2;
        for (int i = 0; i < iArr.length; i++) {
            int i2 = iArr[i];
            int iN = (n(Color.red(i2), 8, 5) << 10) | (n(Color.green(i2), 8, 5) << 5) | n(Color.blue(i2), 8, 5);
            iArr[i] = iN;
            iArr2[iN] = iArr2[iN] + 1;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < 32768; i4++) {
            if (iArr2[i4] > 0) {
                int iRgb = Color.rgb(n((i4 >> 10) & 31, 5, 8), n((i4 >> 5) & 31, 5, 8), n(i4 & 31, 5, 8));
                float[] fArr = (float[]) this.x;
                ln2.a(Color.red(iRgb), Color.green(iRgb), Color.blue(iRgb), fArr);
                if (t(fArr)) {
                    iArr2[i4] = 0;
                }
            }
            if (iArr2[i4] > 0) {
                i3++;
            }
        }
        int[] iArr3 = new int[i3];
        this.t = iArr3;
        int i5 = 0;
        for (int i6 = 0; i6 < 32768; i6++) {
            if (iArr2[i6] > 0) {
                iArr3[i5] = i6;
                i5++;
            }
        }
        if (i3 <= 16) {
            this.v = new ArrayList();
            for (int i7 = 0; i7 < i3; i7++) {
                int i8 = iArr3[i7];
                ((ArrayList) this.v).add(new m3b(Color.rgb(n((i8 >> 10) & 31, 5, 8), n((i8 >> 5) & 31, 5, 8), n(i8 & 31, 5, 8)), iArr2[i8]));
            }
            return;
        }
        PriorityQueue<am2> priorityQueue = new PriorityQueue(16, y);
        priorityQueue.offer(new am2(this, 0, ((int[]) this.t).length - 1));
        while (priorityQueue.size() < 16 && (am2Var = (am2) priorityQueue.poll()) != null) {
            int i9 = am2Var.b;
            int iMin = am2Var.a;
            if ((i9 + 1) - iMin <= 1) {
                break;
            }
            bm2 bm2Var = am2Var.j;
            if ((i9 + 1) - iMin > 1) {
                int i10 = am2Var.e - am2Var.d;
                int i11 = am2Var.g - am2Var.f;
                int i12 = am2Var.i - am2Var.h;
                int i13 = (i10 < i11 || i10 < i12) ? (i11 < i10 || i11 < i12) ? -1 : -2 : -3;
                int[] iArr4 = (int[]) bm2Var.t;
                int[] iArr5 = (int[]) bm2Var.u;
                m(i13, iMin, i9, iArr4);
                Arrays.sort(iArr4, iMin, am2Var.b + 1);
                m(i13, iMin, am2Var.b, iArr4);
                int i14 = am2Var.c / 2;
                int i15 = 0;
                int i16 = iMin;
                while (true) {
                    int i17 = am2Var.b;
                    if (i16 > i17) {
                        break;
                    }
                    i15 += iArr5[iArr4[i16]];
                    if (i15 >= i14) {
                        iMin = Math.min(i17 - 1, i16);
                        break;
                    }
                    i16++;
                }
                am2 am2Var2 = new am2(bm2Var, iMin + 1, am2Var.b);
                am2Var.b = iMin;
                am2Var.a();
                priorityQueue.offer(am2Var2);
                priorityQueue.offer(am2Var);
            } else {
                ds.r("Can not split a box with only 1 color");
                throw null;
            }
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        for (am2 am2Var3 : priorityQueue) {
            bm2 bm2Var2 = am2Var3.j;
            int[] iArr6 = (int[]) bm2Var2.t;
            int[] iArr7 = (int[]) bm2Var2.u;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            for (int i22 = am2Var3.a; i22 <= am2Var3.b; i22++) {
                int i23 = iArr6[i22];
                int i24 = iArr7[i23];
                i19 += i24;
                i18 = (((i23 >> 10) & 31) * i24) + i18;
                i20 = (((i23 >> 5) & 31) * i24) + i20;
                i21 += i24 * (i23 & 31);
            }
            float f = i19;
            m3b m3bVar = new m3b(Color.rgb(n(Math.round(i18 / f), 5, 8), n(Math.round(i20 / f), 5, 8), n(Math.round(i21 / f), 5, 8)), i19);
            if (!t(m3bVar.b())) {
                arrayList.add(m3bVar);
            }
        }
        this.v = arrayList;
    }

    public bm2(jn6 jn6Var, String str, ha7 ha7Var, vk1 vk1Var, o83 o83Var, int i) {
        this.q = (byte) 1;
        vk1Var = (i & 8) != 0 ? vk1.q : vk1Var;
        o83Var = (i & 16) != 0 ? g60.a : o83Var;
        jn6Var.getClass();
        ha7Var.getClass();
        o83Var.getClass();
        this.t = jn6Var;
        this.u = str;
        this.v = ha7Var;
        this.w = vk1Var;
        this.x = o83Var;
    }

    public bm2(qy2 qy2Var) {
        this.q = (byte) 5;
        this.v = ql2.A1(qy2Var.a);
        this.t = ql2.A1(qy2Var.b);
        this.u = ql2.A1(qy2Var.c);
        List list = (List) qy2Var.f.getValue();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new bf0((k3b) it.next(), (byte) 6));
        }
        this.w = arrayList;
        List list2 = (List) qy2Var.g.getValue();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new py2((iv3) it2.next(), (byte) 1));
        }
        this.x = arrayList2;
    }

    public bm2(oyg oygVar) {
        this.q = (byte) 8;
        this.t = oygVar;
        this.w = om6.a;
        this.x = tg5.a;
    }

    public bm2(mp3 mp3Var, List list, yb3 yb3Var) {
        this.q = (byte) 6;
        yb3Var.getClass();
        this.x = mp3Var;
        this.t = new v4a();
        this.u = e77.a();
        this.v = yb3Var;
        this.w = ql2.y1(list);
    }
}
