package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.util.Log;
import com.revenuecat.purchases.amazon.purchasing.ProxyAmazonBillingActivity;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zic implements gjc {
    public final tx3 q;
    public final LinkedHashMap t = new LinkedHashMap();
    public final LinkedHashMap u = new LinkedHashMap();

    public zic(tx3 tx3Var, Context context) {
        this.q = tx3Var;
    }

    @Override // defpackage.gjc
    public final void e(Handler handler, Activity activity, String str, oag oagVar, hn hnVar, j0 j0Var) {
        String strL;
        String str2;
        activity.getClass();
        qe8 qe8Var = qe8.PURCHASE;
        zh zhVar = new zh(qe8Var, oagVar, (byte) 28);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str2 = (String) zhVar.b();
                    Log.d(strL, str2);
                }
                yic yicVar = new yic(handler, this, oagVar, hnVar, j0Var);
                int i = ProxyAmazonBillingActivity.t;
                String id = oagVar.getId();
                tx3 tx3Var = this.q;
                id.getClass();
                Intent intent = new Intent(activity, (Class<?>) ProxyAmazonBillingActivity.class);
                intent.putExtra("result_receiver", yicVar);
                intent.putExtra("sku", id);
                intent.putExtra("purchasing_service_provider", tx3Var);
                activity.startActivity(intent);
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                yic yicVar2 = new yic(handler, this, oagVar, hnVar, j0Var);
                int i2 = ProxyAmazonBillingActivity.t;
                String id2 = oagVar.getId();
                tx3 tx3Var2 = this.q;
                id2.getClass();
                Intent intent2 = new Intent(activity, (Class<?>) ProxyAmazonBillingActivity.class);
                intent2.putExtra("result_receiver", yicVar2);
                intent2.putExtra("sku", id2);
                intent2.putExtra("purchasing_service_provider", tx3Var2);
                activity.startActivity(intent2);
                break;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                yic yicVar3 = new yic(handler, this, oagVar, hnVar, j0Var);
                int i3 = ProxyAmazonBillingActivity.t;
                String id3 = oagVar.getId();
                tx3 tx3Var3 = this.q;
                id3.getClass();
                Intent intent3 = new Intent(activity, (Class<?>) ProxyAmazonBillingActivity.class);
                intent3.putExtra("result_receiver", yicVar3);
                intent3.putExtra("sku", id3);
                intent3.putExtra("purchasing_service_provider", tx3Var3);
                activity.startActivity(intent3);
                break;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                yic yicVar4 = new yic(handler, this, oagVar, hnVar, j0Var);
                int i4 = ProxyAmazonBillingActivity.t;
                String id4 = oagVar.getId();
                tx3 tx3Var4 = this.q;
                id4.getClass();
                Intent intent4 = new Intent(activity, (Class<?>) ProxyAmazonBillingActivity.class);
                intent4.putExtra("result_receiver", yicVar4);
                intent4.putExtra("sku", id4);
                intent4.putExtra("purchasing_service_provider", tx3Var4);
                activity.startActivity(intent4);
                break;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str2 = (String) zhVar.b();
                    Log.d(strL, str2);
                }
                yic yicVar5 = new yic(handler, this, oagVar, hnVar, j0Var);
                int i5 = ProxyAmazonBillingActivity.t;
                String id5 = oagVar.getId();
                tx3 tx3Var5 = this.q;
                id5.getClass();
                Intent intent5 = new Intent(activity, (Class<?>) ProxyAmazonBillingActivity.class);
                intent5.putExtra("result_receiver", yicVar5);
                intent5.putExtra("sku", id5);
                intent5.putExtra("purchasing_service_provider", tx3Var5);
                activity.startActivity(intent5);
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                yic yicVar6 = new yic(handler, this, oagVar, hnVar, j0Var);
                int i6 = ProxyAmazonBillingActivity.t;
                String id6 = oagVar.getId();
                tx3 tx3Var6 = this.q;
                id6.getClass();
                Intent intent6 = new Intent(activity, (Class<?>) ProxyAmazonBillingActivity.class);
                intent6.putExtra("result_receiver", yicVar6);
                intent6.putExtra("sku", id6);
                intent6.putExtra("purchasing_service_provider", tx3Var6);
                activity.startActivity(intent6);
                break;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                yic yicVar7 = new yic(handler, this, oagVar, hnVar, j0Var);
                int i7 = ProxyAmazonBillingActivity.t;
                String id7 = oagVar.getId();
                tx3 tx3Var7 = this.q;
                id7.getClass();
                Intent intent7 = new Intent(activity, (Class<?>) ProxyAmazonBillingActivity.class);
                intent7.putExtra("result_receiver", yicVar7);
                intent7.putExtra("sku", id7);
                intent7.putExtra("purchasing_service_provider", tx3Var7);
                activity.startActivity(intent7);
                break;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str2 = (String) zhVar.b();
                    Log.d(strL, str2);
                }
                yic yicVar8 = new yic(handler, this, oagVar, hnVar, j0Var);
                int i8 = ProxyAmazonBillingActivity.t;
                String id8 = oagVar.getId();
                tx3 tx3Var8 = this.q;
                id8.getClass();
                Intent intent8 = new Intent(activity, (Class<?>) ProxyAmazonBillingActivity.class);
                intent8.putExtra("result_receiver", yicVar8);
                intent8.putExtra("sku", id8);
                intent8.putExtra("purchasing_service_provider", tx3Var8);
                activity.startActivity(intent8);
                break;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str2 = (String) zhVar.b();
                    Log.d(strL, str2);
                }
                yic yicVar9 = new yic(handler, this, oagVar, hnVar, j0Var);
                int i9 = ProxyAmazonBillingActivity.t;
                String id9 = oagVar.getId();
                tx3 tx3Var9 = this.q;
                id9.getClass();
                Intent intent9 = new Intent(activity, (Class<?>) ProxyAmazonBillingActivity.class);
                intent9.putExtra("result_receiver", yicVar9);
                intent9.putExtra("sku", id9);
                intent9.putExtra("purchasing_service_provider", tx3Var9);
                activity.startActivity(intent9);
                break;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                yic yicVar10 = new yic(handler, this, oagVar, hnVar, j0Var);
                int i10 = ProxyAmazonBillingActivity.t;
                String id10 = oagVar.getId();
                tx3 tx3Var10 = this.q;
                id10.getClass();
                Intent intent10 = new Intent(activity, (Class<?>) ProxyAmazonBillingActivity.class);
                intent10.putExtra("result_receiver", yicVar10);
                intent10.putExtra("sku", id10);
                intent10.putExtra("purchasing_service_provider", tx3Var10);
                activity.startActivity(intent10);
                break;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                yic yicVar11 = new yic(handler, this, oagVar, hnVar, j0Var);
                int i11 = ProxyAmazonBillingActivity.t;
                String id11 = oagVar.getId();
                tx3 tx3Var11 = this.q;
                id11.getClass();
                Intent intent11 = new Intent(activity, (Class<?>) ProxyAmazonBillingActivity.class);
                intent11.putExtra("result_receiver", yicVar11);
                intent11.putExtra("sku", id11);
                intent11.putExtra("purchasing_service_provider", tx3Var11);
                activity.startActivity(intent11);
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                yic yicVar12 = new yic(handler, this, oagVar, hnVar, j0Var);
                int i12 = ProxyAmazonBillingActivity.t;
                String id12 = oagVar.getId();
                tx3 tx3Var12 = this.q;
                id12.getClass();
                Intent intent12 = new Intent(activity, (Class<?>) ProxyAmazonBillingActivity.class);
                intent12.putExtra("result_receiver", yicVar12);
                intent12.putExtra("sku", id12);
                intent12.putExtra("purchasing_service_provider", tx3Var12);
                activity.startActivity(intent12);
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                yic yicVar13 = new yic(handler, this, oagVar, hnVar, j0Var);
                int i13 = ProxyAmazonBillingActivity.t;
                String id13 = oagVar.getId();
                tx3 tx3Var13 = this.q;
                id13.getClass();
                Intent intent13 = new Intent(activity, (Class<?>) ProxyAmazonBillingActivity.class);
                intent13.putExtra("result_receiver", yicVar13);
                intent13.putExtra("sku", id13);
                intent13.putExtra("purchasing_service_provider", tx3Var13);
                activity.startActivity(intent13);
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                yic yicVar14 = new yic(handler, this, oagVar, hnVar, j0Var);
                int i14 = ProxyAmazonBillingActivity.t;
                String id14 = oagVar.getId();
                tx3 tx3Var14 = this.q;
                id14.getClass();
                Intent intent14 = new Intent(activity, (Class<?>) ProxyAmazonBillingActivity.class);
                intent14.putExtra("result_receiver", yicVar14);
                intent14.putExtra("sku", id14);
                intent14.putExtra("purchasing_service_provider", tx3Var14);
                activity.startActivity(intent14);
                break;
            default:
                qp3.c();
                break;
        }
    }
}
