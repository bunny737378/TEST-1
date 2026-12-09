package defpackage;

import android.animation.ValueAnimator;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewStructure;
import android.view.Window;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import com.cinopsys.movieshows.R;
import com.cinopsys.movieshows.feature.widget.progress.ShowsProgressProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bs {
    public static yu a;
    public static yu b;

    public static final b4b A(uu5 uu5Var) {
        n95 n95Var;
        Integer numValueOf;
        t95 t95Var = (t95) uu5Var.k(w95.a);
        ja3 ja3Var = null;
        x85 x85Var = t95Var != null ? t95Var.a : null;
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (objT == obj) {
            Object b4bVar = new b4b(x85Var != null ? x85Var.d() : 22.0f);
            uu5Var.t0(b4bVar);
            objT = b4bVar;
        }
        b4b b4bVar2 = (b4b) objT;
        if (x85Var != null) {
            n95Var = (n95) ((f4b) x85Var.b).getValue();
            numValueOf = Integer.valueOf(((c4b) x85Var.c).h());
        } else {
            n95Var = null;
            numValueOf = null;
        }
        boolean zG = uu5Var.g(x85Var);
        Object objT2 = uu5Var.T();
        if (zG || objT2 == obj) {
            objT2 = new n93((byte) 18, ja3Var, x85Var, b4bVar2);
            uu5Var.t0(objT2);
        }
        jn4.j(x85Var, n95Var, numValueOf, (ut5) objT2, uu5Var);
        return b4bVar2;
    }

    public static final et5 B(c85 c85Var, Context context, gt5 gt5Var) {
        Object ekgVar;
        c85Var.getClass();
        context.getClass();
        if (c85Var != c85.E) {
            switch (c85Var.ordinal()) {
                case 0:
                case 12:
                    ekgVar = null;
                    break;
                case 1:
                    ekgVar = new ekg(null, null, 7);
                    break;
                case 2:
                    ekgVar = new ekg(null, null, 3);
                    break;
                case 3:
                    ekgVar = new ekg("COPY_ACTIVITY", null, 6);
                    break;
                case 4:
                    ekgVar = new f44(null, null, null);
                    break;
                case 5:
                    ekgVar = new ige("APPEARANCE", "APP_ICON");
                    break;
                case 6:
                    ekgVar = new ige("APPEARANCE", "LIQUID_GLASS");
                    break;
                case 7:
                    ekgVar = xbg.INSTANCE;
                    break;
                case 8:
                    ekgVar = new s3g(null);
                    break;
                case 9:
                    ekgVar = new ige("TRACKING", "QUICK_RATE_BUTTONS");
                    break;
                case 10:
                    ekgVar = new hja(null);
                    break;
                case 11:
                    ekgVar = new ige("CUSTOMIZATION", "REORDER_PROFILE_SECTIONS");
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    ekgVar = mb.INSTANCE;
                    break;
                default:
                    qp3.c();
                    return null;
            }
            if (ekgVar != null && gt5Var != null) {
                return new m12(gt5Var, ekgVar, (byte) 27);
            }
        } else {
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
            if (Build.VERSION.SDK_INT >= 26 && appWidgetManager.isRequestPinAppWidgetSupported()) {
                return new m12(appWidgetManager, context, (byte) 28);
            }
        }
        return null;
    }

    public static final void C(AppWidgetManager appWidgetManager, Context context) {
        appWidgetManager.requestPinAppWidget(new ComponentName(context, (Class<?>) ShowsProgressProvider.class), null, null);
    }

    public static final Object D(Context context, Bitmap bitmap, kg0 kg0Var) {
        ay3 ay3Var = xc4.a;
        return i53.T(gx3.u, new ryd((byte) 1, null, context, bitmap), kg0Var);
    }

    public static void E(Context context, TextClassification textClassification) throws PendingIntent.CanceledException {
        String text = textClassification.getText();
        PendingIntent activity = PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592);
        if (Build.VERSION.SDK_INT >= 34) {
            o4.r(activity);
        } else {
            activity.send();
        }
    }

    public static void F(MenuItem menuItem, char c, int i) {
        menuItem.setAlphabeticShortcut(c, i);
    }

    public static void G(ViewStructure viewStructure, String[] strArr) {
        viewStructure.setAutofillHints(strArr);
    }

    public static void H(ViewStructure viewStructure, AutofillId autofillId, int i) {
        viewStructure.setAutofillId(autofillId, i);
    }

    public static void I(ViewStructure viewStructure, int i) {
        viewStructure.setAutofillType(i);
    }

    public static void J(ViewStructure viewStructure, AutofillValue autofillValue) {
        viewStructure.setAutofillValue(autofillValue);
    }

    public static void K(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setContentDescription(charSequence);
    }

    public static void L(ViewStructure viewStructure, boolean z) {
        viewStructure.setDataIsSensitive(z);
    }

    public static void M(MenuItem menuItem, ColorStateList colorStateList) {
        menuItem.setIconTintList(colorStateList);
    }

    public static void N(MenuItem menuItem, PorterDuff.Mode mode) {
        menuItem.setIconTintMode(mode);
    }

    public static void O(ViewStructure viewStructure) {
        viewStructure.setInputType(129);
    }

    public static void P(MenuItem menuItem, char c, int i) {
        menuItem.setNumericShortcut(c, i);
    }

    public static void Q(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setTooltipText(charSequence);
    }

    public static void R(View view, CharSequence charSequence) {
        view.setTooltipText(charSequence);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object S(Context context, Bitmap bitmap, la3 la3Var) {
        nje njeVar;
        if (la3Var instanceof nje) {
            njeVar = (nje) la3Var;
            int i = njeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                njeVar.x = i - Integer.MIN_VALUE;
            } else {
                njeVar = new nje(la3Var);
            }
        } else {
            njeVar = new nje(la3Var);
        }
        Object objT = njeVar.w;
        int i2 = njeVar.x;
        ja3 ja3Var = null;
        boolean z = true;
        if (i2 == 0) {
            d26.N(objT);
            ay3 ay3Var = xc4.a;
            gx3 gx3Var = gx3.u;
            t6a t6aVar = new t6a((byte) 17, ja3Var, context, bitmap);
            njeVar.v = context;
            njeVar.x = 1;
            objT = i53.T(gx3Var, t6aVar, njeVar);
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            context = njeVar.v;
            d26.N(objT);
        }
        File file = (File) objT;
        if (file == null) {
            return Boolean.FALSE;
        }
        Uri uriC = FileProvider.b(0, context, context.getPackageName() + ".fileprovider").c(file);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/png");
        intent.putExtra("android.intent.extra.STREAM", uriC);
        intent.setClipData(ClipData.newRawUri(null, uriC));
        intent.addFlags(1);
        try {
            context.startActivity(Intent.createChooser(intent, null));
        } catch (ActivityNotFoundException unused) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static void T(Context context, Intent intent) {
        context.startForegroundService(intent);
    }

    public static CharSequence U(AutofillValue autofillValue) {
        return autofillValue.getTextValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0066, code lost:
    
        if (r7 == r5) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object V(defpackage.j56 r6, defpackage.la3 r7) {
        /*
            boolean r0 = r7 instanceof defpackage.pje
            if (r0 == 0) goto L13
            r0 = r7
            pje r0 = (defpackage.pje) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            pje r0 = new pje
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.v
            int r1 = r0.w
            r2 = 2
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.d26.N(r7)
            goto L69
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r4
        L31:
            defpackage.d26.N(r7)
            goto L40
        L35:
            defpackage.d26.N(r7)
            r0.w = r3
            java.lang.Object r7 = r6.n(r0)
            if (r7 == r5) goto L68
        L40:
            rt6 r7 = (defpackage.rt6) r7
            android.graphics.Bitmap r6 = defpackage.p37.b(r7)
            int r7 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r7 < r1) goto L54
            android.graphics.Bitmap$Config r7 = r6.getConfig()
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.HARDWARE
            if (r7 == r1) goto L55
        L54:
            r3 = 0
        L55:
            if (r3 == 0) goto L6f
            ay3 r7 = defpackage.xc4.a
            tf1 r1 = new tf1
            r3 = 16
            r1.<init>(r6, r4, r3)
            r0.w = r2
            java.lang.Object r7 = defpackage.i53.T(r7, r1, r0)
            if (r7 != r5) goto L69
        L68:
            return r5
        L69:
            r7.getClass()
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            return r7
        L6f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bs.V(j56, la3):java.lang.Object");
    }

    public static int a(ViewStructure viewStructure) {
        return viewStructure.addChildCount(1);
    }

    public static boolean b(Canvas canvas, Path path) {
        return canvas.clipOutPath(path);
    }

    public static boolean c(Canvas canvas, float f, float f2, float f3, float f4) {
        return canvas.clipOutRect(f, f2, f3, f4);
    }

    public static boolean d(Canvas canvas, int i, int i2, int i3, int i4) {
        return canvas.clipOutRect(i, i2, i3, i4);
    }

    public static boolean e(Canvas canvas, Rect rect) {
        return canvas.clipOutRect(rect);
    }

    public static boolean f(Canvas canvas, RectF rectF) {
        return canvas.clipOutRect(rectF);
    }

    public static final dc5 g(boolean z) {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        if (z) {
            yu yuVar = a;
            if (yuVar != null) {
                return yuVar;
            }
            yu yuVar2 = new yu(AutofillValue.forToggle(true));
            a = yuVar2;
            return yuVar2;
        }
        yu yuVar3 = b;
        if (yuVar3 != null) {
            return yuVar3;
        }
        yu yuVar4 = new yu(AutofillValue.forToggle(false));
        b = yuVar4;
        return yuVar4;
    }

    public static final yu h(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new yu(AutofillValue.forText(h8e.z0(charSequence)));
        }
        return null;
    }

    public static final d85 i(g85 g85Var) {
        g85Var.getClass();
        switch (g85Var.ordinal()) {
            case 0:
                return new d85(R.string.tip_quick_menu_title, R.string.tip_quick_menu_body, qqh.e());
            case 1:
                return new d85(R.string.tip_backdate_watch_title, R.string.tip_backdate_watch_body, jz1.E());
            case 2:
                return new d85(R.string.tip_season_watched_title, R.string.tip_season_watched_body, ry1.v());
            case 3:
                return new d85(R.string.tip_show_progress_title, R.string.tip_show_progress_body, cz1.g0());
            case 4:
                return new d85(R.string.tip_mark_previous_title, R.string.tip_mark_previous_body, dr4.J());
            case 5:
                return new d85(R.string.tip_select_history_title, R.string.tip_select_history_body, ry1.u());
            case 6:
                return new d85(R.string.tip_unknown_date_title, R.string.tip_unknown_date_body, jz1.E());
            case 7:
                return new d85(R.string.tip_spoilers_title, R.string.tip_spoilers_body, qsh.o());
            case 8:
                return new d85(R.string.tip_quick_rate_title, R.string.tip_quick_rate_body, a7e.T0());
            case 9:
                return new d85(R.string.tip_imdb_search_title, R.string.tip_imdb_search_body, q7b.Q());
            case 10:
                return new d85(R.string.tip_my_services_title, R.string.tip_my_services_body, wj7.D());
            case 11:
                return new d85(R.string.tip_exclude_filters_title, R.string.tip_exclude_filters_body, dr4.H());
            case 12:
                return new d85(R.string.tip_smart_lists_title, R.string.tip_smart_lists_body, dbb.H());
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new d85(R.string.tip_trakt_list_details_title, R.string.tip_trakt_list_details_body, lt4.G());
            case 14:
                return new d85(R.string.tip_dynamic_lists_title, R.string.tip_dynamic_lists_body, rpe.L());
            case 15:
                return new d85(R.string.tip_follow_lists_title, R.string.tip_follow_lists_body, dbg.T());
            case 16:
                return new d85(R.string.tip_list_progress_title, R.string.tip_list_progress_body, s6e.J());
            case 17:
                return new d85(R.string.tip_add_from_lists_title, R.string.tip_add_from_lists_body, fcb.F());
            case 18:
                return new d85(R.string.tip_shared_lists_title, R.string.tip_shared_lists_body, gq4.U());
            case 19:
                return new d85(R.string.tip_memories_title, R.string.tip_memories_body, dbg.U());
            case 20:
                return new d85(R.string.tip_detailed_stats_title, R.string.tip_detailed_stats_body, rpe.M());
            case 21:
                return new d85(R.string.tip_share_cards_title, R.string.tip_share_cards_body, as4.L());
            case 22:
                return new d85(R.string.tip_sync_guide_title, R.string.tip_sync_guide_body, yg7.G());
            case 23:
                return new d85(R.string.tip_second_service_title, R.string.tip_second_service_body, gk7.t());
            case 24:
                jw6 jw6VarB = q6e.c;
                if (jw6VarB == null) {
                    iw6 iw6Var = new iw6("Filled.SwapHoriz", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar = new h1g(-72057594037927936L);
                    q6b q6bVarE = cg5.e(6.99f, 11.0f, 3.0f, 15.0f);
                    q6bVarE.i(3.99f, 4.0f);
                    q6bVarE.o(-3.0f);
                    q6bVarE.f(14.0f);
                    q6bVarE.o(-2.0f);
                    q6bVarE.f(6.99f);
                    q6bVarE.o(-3.0f);
                    q6bVarE.c();
                    q6bVarE.j(21.0f, 9.0f);
                    q6bVarE.i(-3.99f, -4.0f);
                    q6bVarE.o(3.0f);
                    q6bVarE.f(10.0f);
                    q6bVarE.o(2.0f);
                    q6bVarE.g(7.01f);
                    q6bVarE.o(3.0f);
                    q6bVarE.h(21.0f, 9.0f);
                    q6bVarE.c();
                    iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
                    jw6VarB = iw6Var.b();
                    q6e.c = jw6VarB;
                }
                return new d85(R.string.tip_switch_backend_title, R.string.tip_switch_backend_body, jw6VarB);
            case 25:
                return new d85(R.string.tip_copy_activity_title, R.string.tip_copy_activity_body, q6e.H());
            case 26:
                jw6 jw6VarB2 = yy1.d;
                if (jw6VarB2 == null) {
                    iw6 iw6Var2 = new iw6("Filled.CloudUpload", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar2 = new h1g(-72057594037927936L);
                    q6b q6bVarI = tb2.i(19.35f, 10.04f);
                    q6bVarI.d(18.67f, 6.59f, 15.64f, 4.0f, 12.0f, 4.0f);
                    q6bVarI.d(9.11f, 4.0f, 6.6f, 5.64f, 5.35f, 8.04f);
                    q6bVarI.d(2.34f, 8.36f, 0.0f, 10.91f, 0.0f, 14.0f);
                    q6bVarI.e(0.0f, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
                    q6bVarI.g(13.0f);
                    q6bVarI.e(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
                    q6bVarI.e(0.0f, -2.64f, -2.05f, -4.78f, -4.65f, -4.96f);
                    q6bVarI.c();
                    q6bVarI.j(14.0f, 13.0f);
                    q6bVarI.o(4.0f);
                    q6bVarI.g(-4.0f);
                    q6bVarI.o(-4.0f);
                    q6bVarI.f(7.0f);
                    q6bVarI.i(5.0f, -5.0f);
                    q6bVarI.i(5.0f, 5.0f);
                    q6bVarI.g(-3.0f);
                    q6bVarI.c();
                    iw6.a(iw6Var2, q6bVarI.a, 0, h1gVar2);
                    jw6VarB2 = iw6Var2.b();
                    yy1.d = jw6VarB2;
                }
                return new d85(R.string.tip_backup_title, R.string.tip_backup_body, jw6VarB2);
            case 27:
                jw6 jw6VarB3 = hz1.b;
                if (jw6VarB3 == null) {
                    iw6 iw6Var3 = new iw6("Filled.DataUsage", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar3 = new h1g(-72057594037927936L);
                    q6b q6bVar = new q6b();
                    q6bVar.j(13.0f, 2.05f);
                    q6bVar.o(3.03f);
                    q6bVar.e(3.39f, 0.49f, 6.0f, 3.39f, 6.0f, 6.92f);
                    q6bVar.e(0.0f, 0.9f, -0.18f, 1.75f, -0.48f, 2.54f);
                    q6bVar.i(2.6f, 1.53f);
                    q6bVar.e(0.56f, -1.24f, 0.88f, -2.62f, 0.88f, -4.07f);
                    q6bVar.e(0.0f, -5.18f, -3.95f, -9.45f, -9.0f, -9.95f);
                    q6bVar.c();
                    q6bVar.j(12.0f, 19.0f);
                    q6bVar.e(-3.87f, 0.0f, -7.0f, -3.13f, -7.0f, -7.0f);
                    q6bVar.e(0.0f, -3.53f, 2.61f, -6.43f, 6.0f, -6.92f);
                    q6bVar.n(2.05f);
                    q6bVar.e(-5.06f, 0.5f, -9.0f, 4.76f, -9.0f, 9.95f);
                    q6bVar.e(0.0f, 5.52f, 4.47f, 10.0f, 9.99f, 10.0f);
                    q6bVar.e(3.31f, 0.0f, 6.24f, -1.61f, 8.06f, -4.09f);
                    q6bVar.i(-2.6f, -1.53f);
                    q6bVar.d(16.17f, 17.98f, 14.21f, 19.0f, 12.0f, 19.0f);
                    q6bVar.c();
                    iw6.a(iw6Var3, q6bVar.a, 0, h1gVar3);
                    jw6VarB3 = iw6Var3.b();
                    hz1.b = jw6VarB3;
                }
                return new d85(R.string.tip_account_usage_title, R.string.tip_account_usage_body, jw6VarB3);
            case 28:
                jw6 jw6VarB4 = c2i.c;
                if (jw6VarB4 == null) {
                    iw6 iw6Var4 = new iw6("Filled.Widgets", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar4 = new h1g(-72057594037927936L);
                    q6b q6bVar2 = new q6b();
                    q6bVar2.j(13.0f, 13.0f);
                    q6bVar2.o(8.0f);
                    q6bVar2.g(8.0f);
                    q6bVar2.o(-8.0f);
                    q6bVar2.g(-8.0f);
                    q6bVar2.c();
                    q6bVar2.j(3.0f, 21.0f);
                    q6bVar2.g(8.0f);
                    q6bVar2.o(-8.0f);
                    q6bVar2.h(3.0f, 13.0f);
                    q6bVar2.o(8.0f);
                    q6bVar2.c();
                    q6bVar2.j(3.0f, 3.0f);
                    q6bVar2.o(8.0f);
                    q6bVar2.g(8.0f);
                    cg5.x(q6bVar2, 11.0f, 3.0f, 3.0f, 3.0f);
                    q6bVar2.j(16.66f, 1.69f);
                    q6bVar2.h(11.0f, 7.34f);
                    q6bVar2.h(16.66f, 13.0f);
                    tb2.B(q6bVar2, 5.66f, -5.66f, -5.66f, -5.65f);
                    iw6.a(iw6Var4, q6bVar2.a, 0, h1gVar4);
                    jw6VarB4 = iw6Var4.b();
                    c2i.c = jw6VarB4;
                }
                return new d85(R.string.tip_widgets_title, R.string.tip_widgets_body, jw6VarB4);
            case 29:
                return new d85(R.string.tip_liquid_glass_title, R.string.tip_liquid_glass_body, hoe.J());
            case 30:
                jw6 jw6VarB5 = k2g.f;
                if (jw6VarB5 == null) {
                    iw6 iw6Var5 = new iw6("Filled.Apps", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar5 = new h1g(-72057594037927936L);
                    q6b q6bVar3 = new q6b();
                    q6bVar3.j(4.0f, 8.0f);
                    q6bVar3.g(4.0f);
                    q6bVar3.h(8.0f, 4.0f);
                    ee6.o(q6bVar3, 4.0f, 4.0f, 4.0f);
                    cg5.B(q6bVar3, 10.0f, 20.0f, 4.0f, -4.0f);
                    q6bVar3.g(-4.0f);
                    q6bVar3.o(4.0f);
                    q6bVar3.c();
                    q6bVar3.j(4.0f, 20.0f);
                    q6bVar3.g(4.0f);
                    q6bVar3.o(-4.0f);
                    q6bVar3.h(4.0f, 16.0f);
                    q6bVar3.o(4.0f);
                    q6bVar3.c();
                    q6bVar3.j(4.0f, 14.0f);
                    q6bVar3.g(4.0f);
                    q6bVar3.o(-4.0f);
                    q6bVar3.h(4.0f, 10.0f);
                    q6bVar3.o(4.0f);
                    q6bVar3.c();
                    cg5.B(q6bVar3, 10.0f, 14.0f, 4.0f, -4.0f);
                    q6bVar3.g(-4.0f);
                    q6bVar3.o(4.0f);
                    q6bVar3.c();
                    q6bVar3.j(16.0f, 4.0f);
                    q6bVar3.o(4.0f);
                    q6bVar3.g(4.0f);
                    q6bVar3.h(20.0f, 4.0f);
                    q6bVar3.g(-4.0f);
                    q6bVar3.c();
                    q6bVar3.j(10.0f, 8.0f);
                    q6bVar3.g(4.0f);
                    tb2.C(q6bVar3, 14.0f, 4.0f, -4.0f, 4.0f);
                    cg5.B(q6bVar3, 16.0f, 14.0f, 4.0f, -4.0f);
                    q6bVar3.g(-4.0f);
                    q6bVar3.o(4.0f);
                    q6bVar3.c();
                    q6bVar3.j(16.0f, 20.0f);
                    q6bVar3.g(4.0f);
                    q6bVar3.o(-4.0f);
                    q6bVar3.g(-4.0f);
                    q6bVar3.o(4.0f);
                    q6bVar3.c();
                    iw6.a(iw6Var5, q6bVar3.a, 0, h1gVar5);
                    jw6VarB5 = iw6Var5.b();
                    k2g.f = jw6VarB5;
                }
                return new d85(R.string.tip_app_icons_title, R.string.tip_app_icons_body, jw6VarB5);
            case 31:
                jw6 jw6VarB6 = cz1.a;
                if (jw6VarB6 == null) {
                    iw6 iw6Var6 = new iw6("Filled.Celebration", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar6 = new h1g(-72057594037927936L);
                    ArrayList arrayList = new ArrayList(32);
                    arrayList.add(new x6b(2.0f, 22.0f));
                    arrayList.add(new e7b(14.0f, -5.0f));
                    arrayList.add(new e7b(-9.0f, -9.0f));
                    arrayList.add(t6b.c);
                    iw6.a(iw6Var6, arrayList, 0, h1gVar6);
                    h1g h1gVar7 = new h1g(-72057594037927936L);
                    q6b q6bVarJ = b3.j(14.53f, 12.53f, 5.59f, -5.59f);
                    q6bVarJ.e(0.49f, -0.49f, 1.28f, -0.49f, 1.77f, 0.0f);
                    q6bVarJ.i(0.59f, 0.59f);
                    q6bVarJ.i(1.06f, -1.06f);
                    q6bVarJ.i(-0.59f, -0.59f);
                    q6bVarJ.e(-1.07f, -1.07f, -2.82f, -1.07f, -3.89f, 0.0f);
                    bvc.t(q6bVarJ, -5.59f, 5.59f, 14.53f, 12.53f);
                    iw6.a(iw6Var6, q6bVarJ.a, 0, h1gVar7);
                    h1g h1gVar8 = new h1g(-72057594037927936L);
                    q6b q6bVarE2 = cg5.e(10.06f, 6.88f, 9.47f, 7.47f);
                    q6bVarE2.i(1.06f, 1.06f);
                    q6bVarE2.i(0.59f, -0.59f);
                    q6bVarE2.e(1.07f, -1.07f, 1.07f, -2.82f, 0.0f, -3.89f);
                    q6bVarE2.i(-0.59f, -0.59f);
                    q6bVarE2.h(9.47f, 4.53f);
                    q6bVarE2.i(0.59f, 0.59f);
                    q6bVarE2.d(10.54f, 5.6f, 10.54f, 6.4f, 10.06f, 6.88f);
                    q6bVarE2.c();
                    iw6.a(iw6Var6, q6bVarE2.a, 0, h1gVar8);
                    h1g h1gVar9 = new h1g(-72057594037927936L);
                    q6b q6bVarJ2 = b3.j(17.06f, 11.88f, -1.59f, 1.59f);
                    q6bVarJ2.i(1.06f, 1.06f);
                    q6bVarJ2.i(1.59f, -1.59f);
                    q6bVarJ2.e(0.49f, -0.49f, 1.28f, -0.49f, 1.77f, 0.0f);
                    q6bVarJ2.i(1.61f, 1.61f);
                    q6bVarJ2.i(1.06f, -1.06f);
                    q6bVarJ2.i(-1.61f, -1.61f);
                    q6bVarJ2.d(19.87f, 10.81f, 18.13f, 10.81f, 17.06f, 11.88f);
                    q6bVarJ2.c();
                    iw6.a(iw6Var6, q6bVarJ2.a, 0, h1gVar9);
                    h1g h1gVar10 = new h1g(-72057594037927936L);
                    q6b q6bVarJ3 = b3.j(15.06f, 5.88f, -3.59f, 3.59f);
                    q6bVarJ3.i(1.06f, 1.06f);
                    q6bVarJ3.i(3.59f, -3.59f);
                    q6bVarJ3.e(1.07f, -1.07f, 1.07f, -2.82f, 0.0f, -3.89f);
                    q6bVarJ3.i(-1.59f, -1.59f);
                    q6bVarJ3.i(-1.06f, 1.06f);
                    q6bVarJ3.i(1.59f, 1.59f);
                    q6bVarJ3.d(15.54f, 4.6f, 15.54f, 5.4f, 15.06f, 5.88f);
                    q6bVarJ3.c();
                    iw6.a(iw6Var6, q6bVarJ3.a, 0, h1gVar10);
                    jw6VarB6 = iw6Var6.b();
                    cz1.a = jw6VarB6;
                }
                return new d85(R.string.tip_seasonal_themes_title, R.string.tip_seasonal_themes_body, jw6VarB6);
            case 32:
                return new d85(R.string.tip_reorder_sections_title, R.string.tip_reorder_sections_body, z6e.X());
            case 33:
                return new d85(R.string.tip_notifications_title, R.string.tip_notifications_body, gk7.w());
            case 34:
                jw6 jw6VarB7 = dr4.a;
                if (jw6VarB7 == null) {
                    iw6 iw6Var7 = new iw6("Filled.Face", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar11 = new h1g(-72057594037927936L);
                    q6b q6bVarI2 = tb2.i(9.0f, 11.75f);
                    q6bVarI2.e(-0.69f, 0.0f, -1.25f, 0.56f, -1.25f, 1.25f);
                    q6bVarI2.m(0.56f, 1.25f, 1.25f, 1.25f);
                    q6bVarI2.m(1.25f, -0.56f, 1.25f, -1.25f);
                    q6bVarI2.m(-0.56f, -1.25f, -1.25f, -1.25f);
                    q6bVarI2.c();
                    q6bVarI2.j(15.0f, 11.75f);
                    q6bVarI2.e(-0.69f, 0.0f, -1.25f, 0.56f, -1.25f, 1.25f);
                    q6bVarI2.m(0.56f, 1.25f, 1.25f, 1.25f);
                    q6bVarI2.m(1.25f, -0.56f, 1.25f, -1.25f);
                    q6bVarI2.m(-0.56f, -1.25f, -1.25f, -1.25f);
                    q6bVarI2.c();
                    q6bVarI2.j(12.0f, 2.0f);
                    q6bVarI2.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                    q6bVarI2.m(4.48f, 10.0f, 10.0f, 10.0f);
                    q6bVarI2.m(10.0f, -4.48f, 10.0f, -10.0f);
                    q6bVarI2.l(17.52f, 2.0f, 12.0f, 2.0f);
                    q6bVarI2.c();
                    q6bVarI2.j(12.0f, 20.0f);
                    q6bVarI2.e(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
                    q6bVarI2.e(0.0f, -0.29f, 0.02f, -0.58f, 0.05f, -0.86f);
                    q6bVarI2.e(2.36f, -1.05f, 4.23f, -2.98f, 5.21f, -5.37f);
                    q6bVarI2.d(11.07f, 8.33f, 14.05f, 10.0f, 17.42f, 10.0f);
                    q6bVarI2.e(0.78f, 0.0f, 1.53f, -0.09f, 2.25f, -0.26f);
                    q6bVarI2.e(0.21f, 0.71f, 0.33f, 1.47f, 0.33f, 2.26f);
                    q6bVarI2.e(0.0f, 4.41f, -3.59f, 8.0f, -8.0f, 8.0f);
                    q6bVarI2.c();
                    iw6.a(iw6Var7, q6bVarI2.a, 0, h1gVar11);
                    jw6VarB7 = iw6Var7.b();
                    dr4.a = jw6VarB7;
                }
                return new d85(R.string.tip_profile_avatars_title, R.string.tip_profile_avatars_body, jw6VarB7);
            case 35:
                jw6 jw6VarB8 = xg7.d;
                if (jw6VarB8 == null) {
                    iw6 iw6Var8 = new iw6("Filled.Palette", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar12 = new h1g(-72057594037927936L);
                    q6b q6bVarI3 = tb2.i(12.0f, 2.0f);
                    q6bVarI3.d(6.49f, 2.0f, 2.0f, 6.49f, 2.0f, 12.0f);
                    q6bVarI3.m(4.49f, 10.0f, 10.0f, 10.0f);
                    q6bVarI3.e(1.38f, 0.0f, 2.5f, -1.12f, 2.5f, -2.5f);
                    q6bVarI3.e(0.0f, -0.61f, -0.23f, -1.2f, -0.64f, -1.67f);
                    q6bVarI3.e(-0.08f, -0.1f, -0.13f, -0.21f, -0.13f, -0.33f);
                    q6bVarI3.e(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
                    q6bVarI3.f(16.0f);
                    q6bVarI3.e(3.31f, 0.0f, 6.0f, -2.69f, 6.0f, -6.0f);
                    q6bVarI3.d(22.0f, 6.04f, 17.51f, 2.0f, 12.0f, 2.0f);
                    q6bVarI3.c();
                    q6bVarI3.j(17.5f, 13.0f);
                    q6bVarI3.e(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
                    q6bVarI3.e(0.0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
                    q6bVarI3.m(1.5f, 0.67f, 1.5f, 1.5f);
                    q6bVarI3.d(19.0f, 12.33f, 18.33f, 13.0f, 17.5f, 13.0f);
                    q6bVarI3.c();
                    q6bVarI3.j(14.5f, 9.0f);
                    q6bVarI3.d(13.67f, 9.0f, 13.0f, 8.33f, 13.0f, 7.5f);
                    q6bVarI3.d(13.0f, 6.67f, 13.67f, 6.0f, 14.5f, 6.0f);
                    q6bVarI3.l(16.0f, 6.67f, 16.0f, 7.5f);
                    q6bVarI3.d(16.0f, 8.33f, 15.33f, 9.0f, 14.5f, 9.0f);
                    q6bVarI3.c();
                    q6bVarI3.j(5.0f, 11.5f);
                    q6bVarI3.d(5.0f, 10.67f, 5.67f, 10.0f, 6.5f, 10.0f);
                    q6bVarI3.l(8.0f, 10.67f, 8.0f, 11.5f);
                    q6bVarI3.d(8.0f, 12.33f, 7.33f, 13.0f, 6.5f, 13.0f);
                    q6bVarI3.l(5.0f, 12.33f, 5.0f, 11.5f);
                    q6bVarI3.c();
                    q6bVarI3.j(11.0f, 7.5f);
                    q6bVarI3.d(11.0f, 8.33f, 10.33f, 9.0f, 9.5f, 9.0f);
                    q6bVarI3.l(8.0f, 8.33f, 8.0f, 7.5f);
                    q6bVarI3.d(8.0f, 6.67f, 8.67f, 6.0f, 9.5f, 6.0f);
                    q6bVarI3.l(11.0f, 6.67f, 11.0f, 7.5f);
                    q6bVarI3.c();
                    iw6.a(iw6Var8, q6bVarI3.a, 0, h1gVar12);
                    jw6VarB8 = iw6Var8.b();
                    xg7.d = jw6VarB8;
                }
                return new d85(R.string.tip_avatar_looks_title, R.string.tip_avatar_looks_body, jw6VarB8);
            case 36:
                return new d85(R.string.tip_animated_avatars_title, R.string.tip_animated_avatars_body, dbg.S());
            case 37:
                jw6 jw6VarB9 = xuh.c;
                if (jw6VarB9 == null) {
                    iw6 iw6Var9 = new iw6("Filled.Wallpaper", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar13 = new h1g(-72057594037927936L);
                    q6b q6bVar4 = new q6b();
                    q6bVar4.j(4.0f, 4.0f);
                    q6bVar4.g(7.0f);
                    q6bVar4.h(11.0f, 2.0f);
                    q6bVar4.h(4.0f, 2.0f);
                    q6bVar4.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    q6bVar4.o(7.0f);
                    q6bVar4.g(2.0f);
                    q6bVar4.h(4.0f, 4.0f);
                    q6bVar4.c();
                    q6bVar4.j(10.0f, 13.0f);
                    q6bVar4.i(-4.0f, 5.0f);
                    q6bVar4.g(12.0f);
                    q6bVar4.i(-3.0f, -4.0f);
                    bvc.t(q6bVar4, -2.03f, 2.71f, 10.0f, 13.0f);
                    q6bVar4.j(17.0f, 8.5f);
                    q6bVar4.e(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
                    q6bVar4.l(14.0f, 7.67f, 14.0f, 8.5f);
                    q6bVar4.m(0.67f, 1.5f, 1.5f, 1.5f);
                    q6bVar4.l(17.0f, 9.33f, 17.0f, 8.5f);
                    q6bVar4.c();
                    q6bVar4.j(20.0f, 2.0f);
                    q6bVar4.g(-7.0f);
                    q6bVar4.o(2.0f);
                    q6bVar4.g(7.0f);
                    q6bVar4.o(7.0f);
                    q6bVar4.g(2.0f);
                    q6bVar4.h(22.0f, 4.0f);
                    q6bVar4.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                    q6bVar4.c();
                    q6bVar4.j(20.0f, 20.0f);
                    q6bVar4.g(-7.0f);
                    q6bVar4.o(2.0f);
                    q6bVar4.g(7.0f);
                    q6bVar4.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    q6bVar4.o(-7.0f);
                    q6bVar4.g(-2.0f);
                    q6bVar4.o(7.0f);
                    q6bVar4.c();
                    q6bVar4.j(4.0f, 13.0f);
                    q6bVar4.h(2.0f, 13.0f);
                    q6bVar4.o(7.0f);
                    q6bVar4.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                    q6bVar4.g(7.0f);
                    q6bVar4.o(-2.0f);
                    q6bVar4.h(4.0f, 20.0f);
                    q6bVar4.o(-7.0f);
                    q6bVar4.c();
                    iw6.a(iw6Var9, q6bVar4.a, 0, h1gVar13);
                    jw6VarB9 = iw6Var9.b();
                    xuh.c = jw6VarB9;
                }
                return new d85(R.string.tip_profile_cover_title, R.string.tip_profile_cover_body, jw6VarB9);
            case 38:
                jw6 jw6VarB10 = ck7.c;
                if (jw6VarB10 == null) {
                    iw6 iw6Var10 = new iw6("Filled.MilitaryTech", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar14 = new h1g(-72057594037927936L);
                    q6b q6bVar5 = new q6b();
                    q6bVar5.j(17.0f, 10.43f);
                    q6bVar5.n(2.0f);
                    q6bVar5.f(7.0f);
                    q6bVar5.o(8.43f);
                    q6bVar5.e(0.0f, 0.35f, 0.18f, 0.68f, 0.49f, 0.86f);
                    q6bVar5.i(4.18f, 2.51f);
                    q6bVar5.i(-0.99f, 2.34f);
                    q6bVar5.i(-3.41f, 0.29f);
                    q6bVar5.i(2.59f, 2.24f);
                    q6bVar5.h(9.07f, 22.0f);
                    q6bVar5.h(12.0f, 20.23f);
                    q6bVar5.h(14.93f, 22.0f);
                    q6bVar5.i(-0.78f, -3.33f);
                    q6bVar5.i(2.59f, -2.24f);
                    q6bVar5.i(-3.41f, -0.29f);
                    q6bVar5.i(-0.99f, -2.34f);
                    q6bVar5.i(4.18f, -2.51f);
                    q6bVar5.d(16.82f, 11.11f, 17.0f, 10.79f, 17.0f, 10.43f);
                    q6bVar5.c();
                    q6bVar5.j(13.0f, 12.23f);
                    q6bVar5.i(-1.0f, 0.6f);
                    q6bVar5.i(-1.0f, -0.6f);
                    q6bVar5.n(3.0f);
                    q6bVar5.g(2.0f);
                    q6bVar5.n(12.23f);
                    q6bVar5.c();
                    iw6.a(iw6Var10, q6bVar5.a, 0, h1gVar14);
                    jw6VarB10 = iw6Var10.b();
                    ck7.c = jw6VarB10;
                }
                return new d85(R.string.tip_supporter_medal_title, R.string.tip_supporter_medal_body, jw6VarB10);
            case 39:
                return new d85(R.string.tip_achievements_title, R.string.tip_achievements_body, rqh.A());
            case 40:
                jw6 jw6VarB11 = k2g.d;
                if (jw6VarB11 == null) {
                    iw6 iw6Var11 = new iw6("Filled.AddReaction", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar15 = new h1g(-72057594037927936L);
                    q6b q6bVar6 = new q6b();
                    q6bVar6.j(18.0f, 9.0f);
                    q6bVar6.n(7.0f);
                    q6bVar6.g(-2.0f);
                    q6bVar6.n(2.84f);
                    q6bVar6.d(14.77f, 2.3f, 13.42f, 2.0f, 11.99f, 2.0f);
                    q6bVar6.d(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                    q6bVar6.m(4.47f, 10.0f, 9.99f, 10.0f);
                    q6bVar6.d(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
                    q6bVar6.e(0.0f, -1.05f, -0.17f, -2.05f, -0.47f, -3.0f);
                    q6bVar6.f(18.0f);
                    q6bVar6.c();
                    q6bVar6.j(15.5f, 8.0f);
                    q6bVar6.d(16.33f, 8.0f, 17.0f, 8.67f, 17.0f, 9.5f);
                    q6bVar6.l(16.33f, 11.0f, 15.5f, 11.0f);
                    q6bVar6.l(14.0f, 10.33f, 14.0f, 9.5f);
                    q6bVar6.l(14.67f, 8.0f, 15.5f, 8.0f);
                    q6bVar6.c();
                    q6bVar6.j(8.5f, 8.0f);
                    q6bVar6.d(9.33f, 8.0f, 10.0f, 8.67f, 10.0f, 9.5f);
                    q6bVar6.l(9.33f, 11.0f, 8.5f, 11.0f);
                    q6bVar6.l(7.0f, 10.33f, 7.0f, 9.5f);
                    q6bVar6.l(7.67f, 8.0f, 8.5f, 8.0f);
                    q6bVar6.c();
                    q6bVar6.j(12.0f, 17.5f);
                    q6bVar6.e(-2.33f, 0.0f, -4.31f, -1.46f, -5.11f, -3.5f);
                    q6bVar6.g(10.22f);
                    q6bVar6.d(16.31f, 16.04f, 14.33f, 17.5f, 12.0f, 17.5f);
                    q6bVar6.c();
                    q6bVar6.j(22.0f, 3.0f);
                    q6bVar6.g(2.0f);
                    q6bVar6.o(2.0f);
                    q6bVar6.g(-2.0f);
                    q6bVar6.o(2.0f);
                    q6bVar6.g(-2.0f);
                    q6bVar6.n(5.0f);
                    q6bVar6.g(-2.0f);
                    q6bVar6.n(3.0f);
                    q6bVar6.g(2.0f);
                    q6bVar6.n(1.0f);
                    q6bVar6.g(2.0f);
                    q6bVar6.n(3.0f);
                    q6bVar6.c();
                    iw6.a(iw6Var11, q6bVar6.a, 0, h1gVar15);
                    jw6VarB11 = iw6Var11.b();
                    k2g.d = jw6VarB11;
                }
                return new d85(R.string.tip_comment_reactions_title, R.string.tip_comment_reactions_body, jw6VarB11);
            case 41:
                jw6 jw6VarB12 = aab.a;
                if (jw6VarB12 == null) {
                    iw6 iw6Var12 = new iw6("Filled.PersonAdd", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar16 = new h1g(-72057594037927936L);
                    q6b q6bVarI4 = tb2.i(15.0f, 12.0f);
                    q6bVarI4.e(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
                    q6bVarI4.m(-1.79f, -4.0f, -4.0f, -4.0f);
                    q6bVarI4.m(-4.0f, 1.79f, -4.0f, 4.0f);
                    q6bVarI4.m(1.79f, 4.0f, 4.0f, 4.0f);
                    lra.y(q6bVarI4, 6.0f, 10.0f, 6.0f, 7.0f);
                    q6bVarI4.h(4.0f, 7.0f);
                    q6bVarI4.o(3.0f);
                    q6bVarI4.h(1.0f, 10.0f);
                    q6bVarI4.o(2.0f);
                    q6bVarI4.g(3.0f);
                    q6bVarI4.o(3.0f);
                    q6bVarI4.g(2.0f);
                    q6bVarI4.o(-3.0f);
                    q6bVarI4.g(3.0f);
                    q6bVarI4.o(-2.0f);
                    q6bVarI4.h(6.0f, 10.0f);
                    q6bVarI4.c();
                    q6bVarI4.j(15.0f, 14.0f);
                    q6bVarI4.e(-2.67f, 0.0f, -8.0f, 1.34f, -8.0f, 4.0f);
                    q6bVarI4.o(2.0f);
                    q6bVarI4.g(16.0f);
                    q6bVarI4.o(-2.0f);
                    q6bVarI4.e(0.0f, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
                    q6bVarI4.c();
                    iw6.a(iw6Var12, q6bVarI4.a, 0, h1gVar16);
                    jw6VarB12 = iw6Var12.b();
                    aab.a = jw6VarB12;
                }
                return new d85(R.string.tip_follow_people_title, R.string.tip_follow_people_body, jw6VarB12);
            case 42:
                jw6 jw6VarB13 = s6e.c;
                if (jw6VarB13 == null) {
                    iw6 iw6Var13 = new iw6("Filled.Shield", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar17 = new h1g(-72057594037927936L);
                    ArrayList arrayList2 = new ArrayList(32);
                    arrayList2.add(new x6b(12.0f, 1.0f));
                    arrayList2.add(new w6b(3.0f, 5.0f));
                    arrayList2.add(new j7b(6.0f));
                    arrayList2.add(new c7b(0.0f, 5.55f, 3.84f, 10.74f, 9.0f, 12.0f));
                    arrayList2.add(new c7b(5.16f, -1.26f, 9.0f, -6.45f, 9.0f, -12.0f));
                    arrayList2.add(new k7b(5.0f));
                    arrayList2.add(new e7b(-9.0f, -4.0f));
                    arrayList2.add(t6b.c);
                    iw6.a(iw6Var13, arrayList2, 0, h1gVar17);
                    jw6VarB13 = iw6Var13.b();
                    s6e.c = jw6VarB13;
                }
                return new d85(R.string.tip_comment_safety_title, R.string.tip_comment_safety_body, jw6VarB13);
            default:
                qp3.c();
                return null;
        }
    }

    public static final boolean j() {
        return Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled();
    }

    public static final String k() {
        gu3 gu3Var = gu3.a;
        return lra.p("cinopsys_", gu3.c(gu3.A(), gu3.J(), "_"), ".png");
    }

    public static void l(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        int i = configuration.colorMode & 3;
        int i2 = configuration2.colorMode & 3;
        if (i != i2) {
            configuration3.colorMode |= i2;
        }
        int i3 = configuration.colorMode & 12;
        int i4 = configuration2.colorMode & 12;
        if (i3 != i4) {
            configuration3.colorMode |= i4;
        }
    }

    public static AutofillValue m(String str) {
        return AutofillValue.forText(h8e.z0(str));
    }

    public static AutofillValue n(boolean z) {
        return AutofillValue.forToggle(z);
    }

    public static float[] o(ColorMatrixColorFilter colorMatrixColorFilter) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrixColorFilter.getColorMatrix(colorMatrix);
        return colorMatrix.getArray();
    }

    public static float p(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHorizontalScrollFactor();
    }

    public static float q(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHorizontalScrollFactor();
    }

    public static float r(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledVerticalScrollFactor();
    }

    public static TextClassifier s(TextView textView) {
        TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
        return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
    }

    public static float t(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledVerticalScrollFactor();
    }

    public static final boolean u(Bitmap bitmap) {
        return Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE;
    }

    public static ViewStructure v(ViewStructure viewStructure, int i) {
        return viewStructure.newChild(i);
    }

    public static void w(Window.Callback callback, boolean z) {
        callback.onPointerCaptureChanged(z);
    }

    public static final void x(zr zrVar, SparseArray sparseArray) {
        vr0 vr0Var = zrVar.b;
        if (vr0Var.a.isEmpty()) {
            return;
        }
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            AutofillValue autofillValueI = z4.i(sparseArray.get(iKeyAt));
            if (autofillValueI.isText()) {
                autofillValueI.getTextValue().toString();
                if (vr0Var.a.get(Integer.valueOf(iKeyAt)) != null) {
                    w46.o();
                    return;
                }
            } else {
                if (autofillValueI.isDate()) {
                    throw new zca("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (autofillValueI.isList()) {
                    throw new zca("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (autofillValueI.isToggle()) {
                    throw new zca("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    public static final void y(zr zrVar, ViewStructure viewStructure) {
        vr0 vr0Var = zrVar.b;
        if (vr0Var.a.isEmpty()) {
            return;
        }
        int iAddChildCount = viewStructure.addChildCount(vr0Var.a.size());
        Iterator it = vr0Var.a.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            int iIntValue = ((Number) entry.getKey()).intValue();
            if (entry.getValue() != null) {
                w46.o();
                return;
            }
            ViewStructure viewStructureNewChild = viewStructure.newChild(iAddChildCount);
            H(viewStructureNewChild, zrVar.c, iIntValue);
            viewStructureNewChild.setId(iIntValue, zrVar.a.getContext().getPackageName(), null, null);
            I(viewStructureNewChild, 1);
            throw null;
        }
    }

    public static Intent z(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, int i) {
        return context.registerReceiver(broadcastReceiver, intentFilter, str, null, i);
    }
}
