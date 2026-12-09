package defpackage;

import android.graphics.Typeface;
import android.text.Html;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SubscriptSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bf6 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;

    public /* synthetic */ bf6(d98 d98Var, String str, byte b) {
        this.q = b;
        this.t = str;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x04ff  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        boolean zI;
        int i;
        h4h h4hVar;
        String url;
        gn5 j88Var;
        f2g f2gVar;
        int i2;
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.t;
        switch (b) {
            case 0:
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.u(l8eVar, str);
                return woiVar;
            case 1:
                qh9 qh9Var = (qh9) obj;
                qh9Var.getClass();
                zI = e77.i(qh9Var.a, str);
                break;
            case 2:
                qh9 qh9Var2 = (qh9) obj;
                qh9Var2.getClass();
                zI = e77.i(qh9Var2.a, str);
                break;
            case 3:
                z30 z30Var = (z30) obj;
                z30Var.getClass();
                int i3 = b40.w;
                h4h h4hVar2 = null;
                Spanned spannedFromHtml = Html.fromHtml(bjb.p("<ContentHandlerReplacementTag />", str), 63, null, d77.t0);
                z30 z30Var2 = new z30(spannedFromHtml.length());
                boolean z = spannedFromHtml instanceof b40;
                StringBuilder sb = z30Var2.q;
                if (z) {
                    z30Var2.c((b40) spannedFromHtml);
                } else {
                    sb.append((CharSequence) spannedFromHtml);
                }
                Object[] spans = spannedFromHtml.getSpans(0, sb.length(), Object.class);
                int length = spans.length;
                int i4 = 0;
                while (i4 < length) {
                    Object obj2 = spans[i4];
                    long jC = ual.c(spannedFromHtml.getSpanStart(obj2), spannedFromHtml.getSpanEnd(obj2));
                    int i5 = h5h.c;
                    int i6 = (int) (jC >> 32);
                    int i7 = (int) (jC & 4294967295L);
                    if (obj2 instanceof AbsoluteSizeSpan) {
                        i = length;
                        h4hVar = h4hVar2;
                    } else {
                        boolean z2 = obj2 instanceof AlignmentSpan;
                        ArrayList arrayList = z30Var2.u;
                        if (z2) {
                            Layout.Alignment alignment = ((AlignmentSpan) obj2).getAlignment();
                            int i8 = alignment == null ? -1 : bm6.a[alignment.ordinal()];
                            if (i8 == 1) {
                                i2 = 5;
                            } else if (i8 != 2) {
                                i2 = i8 != 3 ? 0 : 6;
                            } else {
                                i2 = 3;
                            }
                            arrayList.add(new y30(new t3b(i2, h4hVar2, 510), i6, i7, null, 8));
                        } else if (obj2 instanceof g40) {
                            g40 g40Var = (g40) obj2;
                            arrayList.add(new y30(i6, i7, new jcg(g40Var.b), g40Var.a));
                        } else if (obj2 instanceof BackgroundColorSpan) {
                            z30Var2.a(new f2g(0L, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, ((long) ((BackgroundColorSpan) obj2).getBackgroundColor()) << 32, (j0h) null, (wie) null, 63487), i6, i7);
                        } else {
                            if (obj2 instanceof iq1) {
                                long j = gq1.e;
                                iq1 iq1Var = (iq1) obj2;
                                int i9 = iq1Var.b;
                                qt.f(j);
                                i = length;
                                long jM = qt.M(e6h.c(j) * i9, j & 1095216660480L);
                                gq1 gq1Var = iq1Var.a;
                                String str2 = null;
                                int i10 = 8;
                                arrayList.add(new y30(new t3b(0, new h4h(jM, jM), 503), i6, i7, str2, i10));
                                arrayList.add(new y30(gq1Var, i6, i7, str2, i10));
                            } else {
                                i = length;
                                if (obj2 instanceof ForegroundColorSpan) {
                                    z30Var2.a(new f2g(((long) ((ForegroundColorSpan) obj2).getForegroundColor()) << 32, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65534), i6, i7);
                                } else if (obj2 instanceof RelativeSizeSpan) {
                                    z30Var2.a(new f2g(0L, qt.M(((RelativeSizeSpan) obj2).getSizeChange(), 8589934592L), (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65533), i6, i7);
                                } else if (obj2 instanceof StrikethroughSpan) {
                                    z30Var2.a(new f2g(0L, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.d, (wie) null, 61439), i6, i7);
                                } else if (obj2 instanceof StyleSpan) {
                                    int style = ((StyleSpan) obj2).getStyle();
                                    if (style == 1) {
                                        f2gVar = new f2g(0L, 0L, po5.A, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65531);
                                    } else if (style != 2) {
                                        f2gVar = style != 3 ? null : new f2g(0L, 0L, po5.A, new fo5(1), (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65523);
                                    } else {
                                        f2gVar = new f2g(0L, 0L, (po5) null, new fo5(1), (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65527);
                                    }
                                    if (f2gVar != null) {
                                        z30Var2.a(f2gVar, i6, i7);
                                    }
                                } else if (obj2 instanceof SubscriptSpan) {
                                    z30Var2.a(new f2g(0L, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, new ge1(-0.5f), (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65279), i6, i7);
                                } else if (obj2 instanceof SuperscriptSpan) {
                                    z30Var2.a(new f2g(0L, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, new ge1(0.5f), (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65279), i6, i7);
                                } else if (obj2 instanceof TypefaceSpan) {
                                    TypefaceSpan typefaceSpan = (TypefaceSpan) obj2;
                                    String family = typefaceSpan.getFamily();
                                    if (e77.i(family, "cursive")) {
                                        j88Var = gn5.w;
                                    } else if (e77.i(family, "monospace")) {
                                        j88Var = gn5.v;
                                    } else if (e77.i(family, "sans-serif")) {
                                        j88Var = gn5.t;
                                    } else if (e77.i(family, "serif")) {
                                        j88Var = gn5.u;
                                    } else {
                                        String family2 = typefaceSpan.getFamily();
                                        if (family2 == null || family2.length() == 0) {
                                            j88Var = null;
                                        } else {
                                            Typeface typefaceCreate = Typeface.create(family2, 0);
                                            Typeface typeface = Typeface.DEFAULT;
                                            if (e77.i(typefaceCreate, typeface) || e77.i(typefaceCreate, Typeface.create(typeface, 0))) {
                                                typefaceCreate = null;
                                            }
                                            if (typefaceCreate != null) {
                                                j88Var = new j88(new vjk(typefaceCreate));
                                            } else {
                                                j88Var = null;
                                            }
                                        }
                                    }
                                    z30Var2.a(new f2g(0L, 0L, (po5) null, (fo5) null, (io5) null, j88Var, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65503), i6, i7);
                                } else if (obj2 instanceof UnderlineSpan) {
                                    z30Var2.a(new f2g(0L, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.c, (wie) null, 61439), i6, i7);
                                } else if ((obj2 instanceof URLSpan) && (url = ((URLSpan) obj2).getURL()) != null) {
                                    h4hVar = null;
                                    arrayList.add(new y30(new ov7(url, null, null), i6, i7, null, 8));
                                }
                            }
                            h4hVar = null;
                        }
                        h4hVar = h4hVar2;
                        i = length;
                    }
                    i4++;
                    h4hVar2 = h4hVar;
                    length = i;
                }
                z30Var.c(z30Var2.j());
                return woiVar;
            case 4:
                l8e l8eVar2 = (l8e) obj;
                j8e.j(l8eVar2, str);
                j8e.r(l8eVar2, 5);
                return woiVar;
            case 5:
                ((v7e) obj).a.put(h8e.a, bn1.N(str));
                return woiVar;
            case 6:
                l8e l8eVar3 = (l8e) obj;
                l8eVar3.getClass();
                j8e.j(l8eVar3, str);
                return woiVar;
            case 7:
                l8e l8eVar4 = (l8e) obj;
                l8eVar4.getClass();
                j8e.j(l8eVar4, str);
                return woiVar;
            case 8:
                l8e l8eVar5 = (l8e) obj;
                l8eVar5.getClass();
                j8e.j(l8eVar5, str);
                return woiVar;
            case 9:
                l8e l8eVar6 = (l8e) obj;
                l8eVar6.getClass();
                j8e.j(l8eVar6, str);
                return woiVar;
            case 10:
                File file = (File) obj;
                file.getClass();
                d98.b(str, file, 12582912L, new n08((byte) 15));
                return woiVar;
            case 11:
                File file2 = (File) obj;
                file2.getClass();
                d98.b(str, file2, 8388608L, new n08((byte) 16));
                return woiVar;
            case 12:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.c("Authorization", str);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                kadVar2.b("token", str);
                kadVar2.b("client_id", "3VvyGbulEvaQjDKX9L3gPm9Fdz4DtlPSirhdxlNL");
                return woiVar;
            case 14:
                kad kadVar3 = (kad) obj;
                kadVar3.getClass();
                kadVar3.b("refresh_token", str);
                kadVar3.b("client_id", "3VvyGbulEvaQjDKX9L3gPm9Fdz4DtlPSirhdxlNL");
                kadVar3.b("grant_type", "refresh_token");
                return woiVar;
            case 15:
                kad kadVar4 = (kad) obj;
                kadVar4.getClass();
                kadVar4.d(str, "username", false);
                return woiVar;
            case 16:
                kad kadVar5 = (kad) obj;
                kadVar5.getClass();
                kadVar5.d(str, "slug", false);
                return woiVar;
            case 17:
                kad kadVar6 = (kad) obj;
                kadVar6.getClass();
                kadVar6.d(str, "username", false);
                return woiVar;
            case 18:
                kad kadVar7 = (kad) obj;
                kadVar7.getClass();
                kadVar7.e(str, "query", false);
                kadVar7.e("poster", "append_to_response", false);
                return woiVar;
            case 19:
                kad kadVar8 = (kad) obj;
                kadVar8.getClass();
                kadVar8.d(str, "username", false);
                kadVar8.e("poster", "append_to_response", false);
                return woiVar;
            case 20:
                kad kadVar9 = (kad) obj;
                kadVar9.getClass();
                kadVar9.d(str, "username", false);
                return woiVar;
            case 21:
                kad kadVar10 = (kad) obj;
                kadVar10.getClass();
                kadVar10.e(str, "cursor", false);
                kadVar10.e(1000, "limit", false);
                return woiVar;
            case 22:
                kad kadVar11 = (kad) obj;
                kadVar11.getClass();
                kadVar11.e(str, "cursor", false);
                kadVar11.e(1000, "limit", false);
                return woiVar;
            case 23:
                kad kadVar12 = (kad) obj;
                kadVar12.getClass();
                kadVar12.e(str, "cursor", false);
                kadVar12.e(1000, "limit", false);
                kadVar12.e("all", "plays", false);
                return woiVar;
            case 24:
                kad kadVar13 = (kad) obj;
                kadVar13.getClass();
                kadVar13.e(str, "cursor", false);
                kadVar13.e(1000, "limit", false);
                return woiVar;
            case 25:
                kad kadVar14 = (kad) obj;
                kadVar14.getClass();
                kadVar14.e(str, "cursor", false);
                kadVar14.e(1000, "limit", false);
                return woiVar;
            case 26:
                kad kadVar15 = (kad) obj;
                kadVar15.getClass();
                kadVar15.e(str, "cursor", false);
                kadVar15.e(1000, "limit", false);
                return woiVar;
            case 27:
                kad kadVar16 = (kad) obj;
                kadVar16.getClass();
                kadVar16.e(str, "cursor", false);
                kadVar16.e(1000, "limit", false);
                return woiVar;
            case 28:
                l8e l8eVar7 = (l8e) obj;
                l8eVar7.getClass();
                j8e.j(l8eVar7, str);
                return woiVar;
            default:
                l8e l8eVar8 = (l8e) obj;
                l8eVar8.getClass();
                j8e.j(l8eVar8, str);
                return woiVar;
        }
        return Boolean.valueOf(zI);
    }

    public /* synthetic */ bf6(String str, byte b) {
        this.q = b;
        this.t = str;
    }
}
