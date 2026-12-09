package defpackage;

import android.util.Log;
import com.amazon.device.iap.model.Product;
import com.amazon.device.iap.model.ProductType;
import java.math.BigDecimal;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class qag {
    public static final Pattern a;

    static {
        Pattern patternCompile = Pattern.compile("(\\d+[[\\.,\\s]\\d+]*)");
        patternCompile.getClass();
        a = patternCompile;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f6  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        if (r4.equals("SemiAnnual") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        if (r4.equals("SemiAnnually") != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
    
        return new defpackage.xbb(6, defpackage.wbb.MONTH, "P6M");
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        if (r4.equals("Annually") != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        return new defpackage.xbb(1, defpackage.wbb.YEAR, "P1Y");
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
    
        if (r4.equals("Annual") == false) goto L37;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x00cb, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.xbb a(java.lang.String r4) {
        /*
            Method dump skipped, instruction units count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qag.a(java.lang.String):xbb");
    }

    public static final zn b(Product product, String str) {
        BigDecimal bigDecimal;
        product.getClass();
        if (product.getPrice() != null) {
            String price = product.getPrice();
            price.getClass();
            Matcher matcher = a.matcher(price);
            if ((matcher.find() ? matcher : null) != null) {
                String strGroup = matcher.group();
                strGroup.getClass();
                String string = xcg.y1(edg.B0(edg.B0(edg.B0(strGroup, " ", "", false), " ", "", false), " ", "", false)).toString();
                List listM1 = xcg.m1(string, new String[]{".", ","}, 6);
                if (listM1.size() != 1) {
                    if (((String) ql2.S0(listM1)).length() == 3) {
                        string = edg.B0(edg.B0(string, ".", "", false), ",", "", false);
                    } else {
                        string = ql2.R0(ql2.H0(listM1), "", null, null, null, 62) + '.' + ((String) ql2.S0(listM1));
                    }
                }
                bigDecimal = new BigDecimal(xcg.y1(string).toString());
            } else {
                bigDecimal = null;
            }
            if (bigDecimal == null) {
                bigDecimal = BigDecimal.ZERO;
            }
            bigDecimal.getClass();
            BigDecimal bigDecimalMultiply = bigDecimal.multiply(new BigDecimal(1000000.0d));
            bigDecimalMultiply.getClass();
            long jLongValue = bigDecimalMultiply.longValue();
            String str2 = (String) wr6.a.get(str);
            sqb sqbVar = new sqb(jLongValue, price, str2 != null ? str2 : "");
            String sku = product.getSku();
            sku.getClass();
            ProductType productType = product.getProductType();
            productType.getClass();
            ntb ntbVarA = qtb.a(productType);
            String title = product.getTitle();
            title.getClass();
            String title2 = product.getTitle();
            title2.getClass();
            String description = product.getDescription();
            description.getClass();
            String subscriptionPeriod = product.getSubscriptionPeriod();
            xbb xbbVarA = subscriptionPeriod != null ? a(subscriptionPeriod) : null;
            String smallIconUrl = product.getSmallIconUrl();
            smallIconUrl.getClass();
            String freeTrialPeriod = product.getFreeTrialPeriod();
            xbb xbbVarA2 = freeTrialPeriod != null ? a(freeTrialPeriod) : null;
            JSONObject json = product.toJSON();
            json.getClass();
            return new zn(sku, ntbVarA, title, title2, description, xbbVarA, sqbVar, smallIconUrl, xbbVarA2, json, null);
        }
        qe8 qe8Var = qe8.AMAZON_ERROR;
        pag pagVar = new pag(qe8Var, product);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), pagVar.b());
                }
                return null;
            case 2:
                Log.e("[Purchases] - ERROR", pagVar.b());
                return null;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), pagVar.b());
                    return null;
                }
                return null;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), pagVar.b());
                    return null;
                }
                return null;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), pagVar.b());
                    return null;
                }
                return null;
            case 6:
                Log.e("[Purchases] - ERROR", pagVar.b());
                return null;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), pagVar.b());
                    return null;
                }
                return null;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), pagVar.b());
                    return null;
                }
                return null;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), pagVar.b());
                    return null;
                }
                return null;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), pagVar.b());
                    return null;
                }
                return null;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), pagVar.b());
                    return null;
                }
                return null;
            case 12:
                Log.e("[Purchases] - ERROR", pagVar.b());
                return null;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), pagVar.b());
                    return null;
                }
                return null;
            case 14:
                Log.e("[Purchases] - ERROR", pagVar.b());
                return null;
            default:
                qp3.c();
                return null;
        }
    }
}
