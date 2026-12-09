package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class lsk implements Iterable, dsk {
    public final String q;

    public lsk(String str) {
        if (str != null) {
            this.q = str;
        } else {
            ds.i("StringValue cannot be null.");
            throw null;
        }
    }

    @Override // defpackage.dsk
    public final Boolean b() {
        return Boolean.valueOf(!this.q.isEmpty());
    }

    @Override // defpackage.dsk
    public final Iterator d() {
        return new isk(this, (byte) 0);
    }

    @Override // defpackage.dsk
    public final Double e() {
        String str = this.q;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof lsk) {
            return this.q.equals(((lsk) obj).q);
        }
        return false;
    }

    @Override // defpackage.dsk
    public final String f() {
        return this.q;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new isk(this, (byte) 1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:103:0x02e3 A[PHI: r8
      0x02e3: PHI (r8v6 boolean) = (r8v12 boolean), (r8v13 boolean), (r8v16 boolean) binds: [B:99:0x02cf, B:100:0x02d1, B:102:0x02e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dsk
    public final dsk o(String str, gi giVar, ArrayList arrayList) {
        String str2;
        int i;
        int i2;
        int i3;
        gi giVar2;
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || "search".equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || "toString".equals(str) || "toUpperCase".equals(str) || "toLocaleUpperCase".equals(str)) {
            str2 = "trim";
        } else {
            str2 = "trim";
            if (!str2.equals(str)) {
                ds.i(str.concat(" is not a String function"));
                return null;
            }
        }
        int iHashCode = str.hashCode();
        String strF = "undefined";
        String str3 = this.q;
        z = false;
        boolean z = false;
        switch (iHashCode) {
            case -1789698943:
                if (str.equals("hasOwnProperty")) {
                    u1l.a(1, "hasOwnProperty", arrayList);
                    dsk dskVarC = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0));
                    boolean zEquals = "length".equals(dskVarC.f());
                    unk unkVar = dsk.n;
                    if (zEquals) {
                        return unkVar;
                    }
                    double dDoubleValue = dskVarC.e().doubleValue();
                    return (dDoubleValue != Math.floor(dDoubleValue) || (i = (int) dDoubleValue) < 0 || i >= str3.length()) ? dsk.o : unkVar;
                }
                ds.i("Command not supported");
                return null;
            case -1776922004:
                if (str.equals("toString")) {
                    u1l.a(0, "toString", arrayList);
                    return this;
                }
                ds.i("Command not supported");
                return null;
            case -1464939364:
                if (str.equals("toLocaleLowerCase")) {
                    u1l.a(0, "toLocaleLowerCase", arrayList);
                    return new lsk(str3.toLowerCase());
                }
                ds.i("Command not supported");
                return null;
            case -1361633751:
                if (str.equals("charAt")) {
                    u1l.c(1, "charAt", arrayList);
                    int iH = arrayList.isEmpty() ? 0 : (int) u1l.h(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).e().doubleValue());
                    return (iH < 0 || iH >= str3.length()) ? dsk.p : new lsk(String.valueOf(str3.charAt(iH)));
                }
                ds.i("Command not supported");
                return null;
            case -1354795244:
                if (str.equals("concat")) {
                    if (!arrayList.isEmpty()) {
                        StringBuilder sb = new StringBuilder(str3);
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            sb.append(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(i4)).f());
                        }
                        return new lsk(sb.toString());
                    }
                    return this;
                }
                ds.i("Command not supported");
                return null;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    u1l.a(0, "toLowerCase", arrayList);
                    return new lsk(str3.toLowerCase(Locale.ENGLISH));
                }
                ds.i("Command not supported");
                return null;
            case -906336856:
                if (str.equals("search")) {
                    u1l.c(1, "search", arrayList);
                    Matcher matcher = Pattern.compile(arrayList.isEmpty() ? "undefined" : ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).f()).matcher(str3);
                    return matcher.find() ? new cpk(Double.valueOf(matcher.start())) : new cpk(Double.valueOf(-1.0d));
                }
                ds.i("Command not supported");
                return null;
            case -726908483:
                if (str.equals("toLocaleUpperCase")) {
                    u1l.a(0, "toLocaleUpperCase", arrayList);
                    return new lsk(str3.toUpperCase());
                }
                ds.i("Command not supported");
                return null;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    u1l.c(2, "lastIndexOf", arrayList);
                    String strF2 = arrayList.size() > 0 ? ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).f() : "undefined";
                    double dDoubleValue2 = arrayList.size() < 2 ? Double.NaN : ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1)).e().doubleValue();
                    return new cpk(Double.valueOf(str3.lastIndexOf(strF2, (int) (Double.isNaN(dDoubleValue2) ? Double.POSITIVE_INFINITY : u1l.h(dDoubleValue2)))));
                }
                ds.i("Command not supported");
                return null;
            case -399551817:
                if (str.equals("toUpperCase")) {
                    u1l.a(0, "toUpperCase", arrayList);
                    return new lsk(str3.toUpperCase(Locale.ENGLISH));
                }
                ds.i("Command not supported");
                return null;
            case 3568674:
                if (str.equals(str2)) {
                    u1l.a(0, "toUpperCase", arrayList);
                    return new lsk(str3.trim());
                }
                ds.i("Command not supported");
                return null;
            case 103668165:
                if (str.equals("match")) {
                    u1l.c(1, "match", arrayList);
                    Matcher matcher2 = Pattern.compile(arrayList.size() <= 0 ? "" : ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).f()).matcher(str3);
                    return matcher2.find() ? new fnk(Arrays.asList(new lsk(matcher2.group()))) : dsk.j;
                }
                ds.i("Command not supported");
                return null;
            case 109526418:
                if (str.equals("slice")) {
                    u1l.c(2, "slice", arrayList);
                    double dH = u1l.h(!arrayList.isEmpty() ? ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).e().doubleValue() : 0.0d);
                    double dMax = dH < 0.0d ? Math.max(((double) str3.length()) + dH, 0.0d) : Math.min(dH, str3.length());
                    double dH2 = u1l.h(arrayList.size() > 1 ? ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1)).e().doubleValue() : str3.length());
                    int i5 = (int) dMax;
                    return new lsk(str3.substring(i5, Math.max(0, ((int) (dH2 < 0.0d ? Math.max(((double) str3.length()) + dH2, 0.0d) : Math.min(dH2, str3.length()))) - i5) + i5));
                }
                ds.i("Command not supported");
                return null;
            case 109648666:
                if (str.equals("split")) {
                    u1l.c(2, "split", arrayList);
                    if (str3.length() == 0) {
                        return new fnk(Arrays.asList(this));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    if (arrayList.isEmpty()) {
                        arrayList2.add(this);
                    } else {
                        String strF3 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).f();
                        long jG = arrayList.size() > 1 ? ((long) u1l.g(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1)).e().doubleValue())) & 4294967295L : 2147483647L;
                        if (jG == 0) {
                            return new fnk();
                        }
                        String[] strArrSplit = str3.split(Pattern.quote(strF3), ((int) jG) + 1);
                        int length = strArrSplit.length;
                        if (!strF3.isEmpty() || length <= 0) {
                            i2 = length;
                            i3 = z;
                        } else {
                            boolean zIsEmpty = strArrSplit[0].isEmpty();
                            i2 = length - 1;
                            i3 = zIsEmpty;
                            z = zIsEmpty;
                            if (!strArrSplit[i2].isEmpty()) {
                                i2 = length;
                                i3 = z;
                            }
                        }
                        if (length > jG) {
                            i2--;
                        }
                        while (i3 < i2) {
                            arrayList2.add(new lsk(strArrSplit[i3]));
                            i3++;
                        }
                    }
                    return new fnk(arrayList2);
                }
                ds.i("Command not supported");
                return null;
            case 530542161:
                if (str.equals("substring")) {
                    u1l.c(2, "substring", arrayList);
                    int iH2 = !arrayList.isEmpty() ? (int) u1l.h(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).e().doubleValue()) : 0;
                    int iH3 = arrayList.size() > 1 ? (int) u1l.h(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1)).e().doubleValue()) : str3.length();
                    int iMin = Math.min(Math.max(iH2, 0), str3.length());
                    int iMin2 = Math.min(Math.max(iH3, 0), str3.length());
                    return new lsk(str3.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
                }
                ds.i("Command not supported");
                return null;
            case 1094496948:
                if (str.equals("replace")) {
                    u1l.c(2, "replace", arrayList);
                    boolean zIsEmpty2 = arrayList.isEmpty();
                    dsk dskVarA = dsk.i;
                    if (!zIsEmpty2) {
                        strF = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).f();
                        if (arrayList.size() > 1) {
                            dskVarA = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1));
                        }
                    }
                    String str4 = strF;
                    int iIndexOf = str3.indexOf(str4);
                    if (iIndexOf >= 0) {
                        if (dskVarA instanceof upk) {
                            dskVarA = ((upk) dskVarA).a(giVar, Arrays.asList(new lsk(str4), new cpk(Double.valueOf(iIndexOf)), this));
                        }
                        String strSubstring = str3.substring(0, iIndexOf);
                        String strF4 = dskVarA.f();
                        String strSubstring2 = str3.substring(str4.length() + iIndexOf);
                        return new lsk(bjb.t(new StringBuilder(strSubstring.length() + String.valueOf(strF4).length() + strSubstring2.length()), strSubstring, strF4, strSubstring2));
                    }
                    return this;
                }
                ds.i("Command not supported");
                return null;
            case 1943291465:
                if (str.equals("indexOf")) {
                    u1l.c(2, "indexOf", arrayList);
                    if (arrayList.size() <= 0) {
                        giVar2 = giVar;
                    } else {
                        giVar2 = giVar;
                        strF = ((fjk) giVar2.b).c(giVar2, (dsk) arrayList.get(0)).f();
                    }
                    return new cpk(Double.valueOf(str3.indexOf(strF, (int) u1l.h(arrayList.size() < 2 ? 0.0d : ((fjk) giVar2.b).c(giVar2, (dsk) arrayList.get(1)).e().doubleValue()))));
                }
                ds.i("Command not supported");
                return null;
            default:
                ds.i("Command not supported");
                return null;
        }
    }

    @Override // defpackage.dsk
    public final dsk p() {
        return new lsk(this.q);
    }

    public final String toString() {
        String str = this.q;
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append('\"');
        sb.append(str);
        sb.append('\"');
        return sb.toString();
    }
}
