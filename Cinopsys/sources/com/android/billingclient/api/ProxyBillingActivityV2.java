package com.android.billingclient.api;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.android.billingclient.api.ProxyBillingActivityV2;
import defpackage.hg;
import defpackage.lg;
import defpackage.nuk;
import defpackage.pg;
import defpackage.pw2;
import defpackage.q57;
import defpackage.zg;

/* JADX INFO: loaded from: classes2.dex */
public class ProxyBillingActivityV2 extends pw2 {
    public zg N;
    public zg O;
    public zg P;
    public zg Q;
    public zg R;
    public zg S;
    public ResultReceiver T;
    public ResultReceiver U;
    public ResultReceiver V;
    public ResultReceiver W;
    public ResultReceiver X;
    public ResultReceiver Y;

    public static final hg n() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            hg hgVar = new hg(ActivityOptions.makeBasic());
            hgVar.b0(3);
            return hgVar;
        }
        if (i < 34) {
            return null;
        }
        hg hgVar2 = new hg(ActivityOptions.makeBasic());
        hgVar2.b0(1);
        return hgVar2;
    }

    @Override // defpackage.pw2, defpackage.ow2, android.app.Activity
    public final void onCreate(Bundle bundle) throws Exception {
        super.onCreate(bundle);
        final byte b = 0;
        this.N = m(new pg((byte) 4), new lg(this) { // from class: yxk
            public final /* synthetic */ ProxyBillingActivityV2 t;

            {
                this.t = this;
            }

            @Override // defpackage.lg
            public final void c(Object obj) {
                byte b2 = b;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.t;
                kg kgVar = (kg) obj;
                switch (b2) {
                    case 0:
                        Intent intent = kgVar.t;
                        int i = nuk.e(intent, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.T;
                        if (resultReceiver != null) {
                            resultReceiver.send(i, intent != null ? intent.getExtras() : null);
                        }
                        int i2 = kgVar.q;
                        if (i2 != -1 || i != 0) {
                            nuk.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = kgVar.t;
                        int i3 = kgVar.q;
                        Bundle extras = intent2 != null ? intent2.getExtras() : null;
                        if (i3 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            nuk.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i3);
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i3);
                        }
                        int i4 = nuk.e(intent2, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.V;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i4, extras);
                        } else {
                            nuk.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
                        }
                        if (i4 != 0) {
                            nuk.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i4);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent3 = kgVar.t;
                        int i5 = nuk.e(intent3, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.X;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i5, intent3 != null ? intent3.getExtras() : null);
                        }
                        int i6 = kgVar.q;
                        if (i6 != -1 || i5 != 0) {
                            nuk.h("ProxyBillingActivityV2", "Billing program info dialog finished with resultCode " + i6 + " and billing's responseCode: " + i5);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        });
        this.O = m(new pg((byte) 4), new lg(this) { // from class: zxk
            public final /* synthetic */ ProxyBillingActivityV2 t;

            {
                this.t = this;
            }

            @Override // defpackage.lg
            public final void c(Object obj) {
                byte b2 = b;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.t;
                kg kgVar = (kg) obj;
                switch (b2) {
                    case 0:
                        Intent intent = kgVar.t;
                        int i = nuk.e(intent, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.U;
                        if (resultReceiver != null) {
                            resultReceiver.send(i, intent != null ? intent.getExtras() : null);
                        }
                        int i2 = kgVar.q;
                        if (i2 != -1 || i != 0) {
                            nuk.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = kgVar.t;
                        int i3 = kgVar.q;
                        Bundle extras = intent2 != null ? intent2.getExtras() : null;
                        if (i3 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            nuk.h("ProxyBillingActivityV2", "Launch external link flow finished with resultCode: " + i3);
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "Launch external link flow finished with error resultCode: " + i3);
                        }
                        int i4 = nuk.e(intent2, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.W;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i4, extras);
                        } else {
                            nuk.h("ProxyBillingActivityV2", "Launch external link flow result receiver is null");
                        }
                        if (i4 != 0) {
                            nuk.h("ProxyBillingActivityV2", "Launch external link flow finished with billing responseCode: " + i4);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent3 = kgVar.t;
                        int i5 = nuk.e(intent3, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.Y;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i5, intent3 != null ? intent3.getExtras() : null);
                        }
                        int i6 = kgVar.q;
                        if (i6 != -1 || i5 != 0) {
                            nuk.h("ProxyBillingActivityV2", "Subscription management action finished with resultCode: " + i6 + " and billing's responseCode: " + i5);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        });
        final byte b2 = 1;
        this.P = m(new pg((byte) 4), new lg(this) { // from class: yxk
            public final /* synthetic */ ProxyBillingActivityV2 t;

            {
                this.t = this;
            }

            @Override // defpackage.lg
            public final void c(Object obj) {
                byte b3 = b2;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.t;
                kg kgVar = (kg) obj;
                switch (b3) {
                    case 0:
                        Intent intent = kgVar.t;
                        int i = nuk.e(intent, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.T;
                        if (resultReceiver != null) {
                            resultReceiver.send(i, intent != null ? intent.getExtras() : null);
                        }
                        int i2 = kgVar.q;
                        if (i2 != -1 || i != 0) {
                            nuk.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = kgVar.t;
                        int i3 = kgVar.q;
                        Bundle extras = intent2 != null ? intent2.getExtras() : null;
                        if (i3 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            nuk.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i3);
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i3);
                        }
                        int i4 = nuk.e(intent2, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.V;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i4, extras);
                        } else {
                            nuk.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
                        }
                        if (i4 != 0) {
                            nuk.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i4);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent3 = kgVar.t;
                        int i5 = nuk.e(intent3, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.X;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i5, intent3 != null ? intent3.getExtras() : null);
                        }
                        int i6 = kgVar.q;
                        if (i6 != -1 || i5 != 0) {
                            nuk.h("ProxyBillingActivityV2", "Billing program info dialog finished with resultCode " + i6 + " and billing's responseCode: " + i5);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        });
        this.Q = m(new pg((byte) 4), new lg(this) { // from class: zxk
            public final /* synthetic */ ProxyBillingActivityV2 t;

            {
                this.t = this;
            }

            @Override // defpackage.lg
            public final void c(Object obj) {
                byte b3 = b2;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.t;
                kg kgVar = (kg) obj;
                switch (b3) {
                    case 0:
                        Intent intent = kgVar.t;
                        int i = nuk.e(intent, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.U;
                        if (resultReceiver != null) {
                            resultReceiver.send(i, intent != null ? intent.getExtras() : null);
                        }
                        int i2 = kgVar.q;
                        if (i2 != -1 || i != 0) {
                            nuk.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = kgVar.t;
                        int i3 = kgVar.q;
                        Bundle extras = intent2 != null ? intent2.getExtras() : null;
                        if (i3 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            nuk.h("ProxyBillingActivityV2", "Launch external link flow finished with resultCode: " + i3);
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "Launch external link flow finished with error resultCode: " + i3);
                        }
                        int i4 = nuk.e(intent2, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.W;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i4, extras);
                        } else {
                            nuk.h("ProxyBillingActivityV2", "Launch external link flow result receiver is null");
                        }
                        if (i4 != 0) {
                            nuk.h("ProxyBillingActivityV2", "Launch external link flow finished with billing responseCode: " + i4);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent3 = kgVar.t;
                        int i5 = nuk.e(intent3, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.Y;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i5, intent3 != null ? intent3.getExtras() : null);
                        }
                        int i6 = kgVar.q;
                        if (i6 != -1 || i5 != 0) {
                            nuk.h("ProxyBillingActivityV2", "Subscription management action finished with resultCode: " + i6 + " and billing's responseCode: " + i5);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        });
        final byte b3 = 2;
        this.R = m(new pg((byte) 4), new lg(this) { // from class: yxk
            public final /* synthetic */ ProxyBillingActivityV2 t;

            {
                this.t = this;
            }

            @Override // defpackage.lg
            public final void c(Object obj) {
                byte b4 = b3;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.t;
                kg kgVar = (kg) obj;
                switch (b4) {
                    case 0:
                        Intent intent = kgVar.t;
                        int i = nuk.e(intent, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.T;
                        if (resultReceiver != null) {
                            resultReceiver.send(i, intent != null ? intent.getExtras() : null);
                        }
                        int i2 = kgVar.q;
                        if (i2 != -1 || i != 0) {
                            nuk.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = kgVar.t;
                        int i3 = kgVar.q;
                        Bundle extras = intent2 != null ? intent2.getExtras() : null;
                        if (i3 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            nuk.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i3);
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i3);
                        }
                        int i4 = nuk.e(intent2, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.V;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i4, extras);
                        } else {
                            nuk.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
                        }
                        if (i4 != 0) {
                            nuk.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i4);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent3 = kgVar.t;
                        int i5 = nuk.e(intent3, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.X;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i5, intent3 != null ? intent3.getExtras() : null);
                        }
                        int i6 = kgVar.q;
                        if (i6 != -1 || i5 != 0) {
                            nuk.h("ProxyBillingActivityV2", "Billing program info dialog finished with resultCode " + i6 + " and billing's responseCode: " + i5);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        });
        this.S = m(new pg((byte) 4), new lg(this) { // from class: zxk
            public final /* synthetic */ ProxyBillingActivityV2 t;

            {
                this.t = this;
            }

            @Override // defpackage.lg
            public final void c(Object obj) {
                byte b4 = b3;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.t;
                kg kgVar = (kg) obj;
                switch (b4) {
                    case 0:
                        Intent intent = kgVar.t;
                        int i = nuk.e(intent, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.U;
                        if (resultReceiver != null) {
                            resultReceiver.send(i, intent != null ? intent.getExtras() : null);
                        }
                        int i2 = kgVar.q;
                        if (i2 != -1 || i != 0) {
                            nuk.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = kgVar.t;
                        int i3 = kgVar.q;
                        Bundle extras = intent2 != null ? intent2.getExtras() : null;
                        if (i3 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            nuk.h("ProxyBillingActivityV2", "Launch external link flow finished with resultCode: " + i3);
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "Launch external link flow finished with error resultCode: " + i3);
                        }
                        int i4 = nuk.e(intent2, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.W;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i4, extras);
                        } else {
                            nuk.h("ProxyBillingActivityV2", "Launch external link flow result receiver is null");
                        }
                        if (i4 != 0) {
                            nuk.h("ProxyBillingActivityV2", "Launch external link flow finished with billing responseCode: " + i4);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent3 = kgVar.t;
                        int i5 = nuk.e(intent3, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.Y;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i5, intent3 != null ? intent3.getExtras() : null);
                        }
                        int i6 = kgVar.q;
                        if (i6 != -1 || i5 != 0) {
                            nuk.h("ProxyBillingActivityV2", "Subscription management action finished with resultCode: " + i6 + " and billing's responseCode: " + i5);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        });
        if (bundle != null) {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.T = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            }
            if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                this.U = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            }
            if (bundle.containsKey("external_offer_flow_result_receiver")) {
                this.V = (ResultReceiver) bundle.getParcelable("external_offer_flow_result_receiver");
            }
            if (bundle.containsKey("launch_external_link_result_receiver")) {
                this.W = (ResultReceiver) bundle.getParcelable("launch_external_link_result_receiver");
            }
            if (bundle.containsKey("billing_program_information_dialog_result_receiver")) {
                this.X = (ResultReceiver) bundle.getParcelable("billing_program_information_dialog_result_receiver");
            }
            if (bundle.containsKey("subscription_management_action_result_receiver")) {
                this.Y = (ResultReceiver) bundle.getParcelable("subscription_management_action_result_receiver");
                return;
            }
            return;
        }
        nuk.g("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            this.T = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
            zg zgVar = this.N;
            pendingIntent.getClass();
            IntentSender intentSender = pendingIntent.getIntentSender();
            intentSender.getClass();
            zgVar.P(new q57(intentSender, null, 0, 0), n());
            return;
        }
        if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
            this.U = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
            zg zgVar2 = this.O;
            pendingIntent2.getClass();
            IntentSender intentSender2 = pendingIntent2.getIntentSender();
            intentSender2.getClass();
            zgVar2.P(new q57(intentSender2, null, 0, 0), n());
            return;
        }
        if (getIntent().hasExtra("external_offer_flow_pending_intent")) {
            PendingIntent pendingIntent3 = (PendingIntent) getIntent().getParcelableExtra("external_offer_flow_pending_intent");
            this.V = (ResultReceiver) getIntent().getParcelableExtra("external_offer_flow_result_receiver");
            zg zgVar3 = this.P;
            pendingIntent3.getClass();
            IntentSender intentSender3 = pendingIntent3.getIntentSender();
            intentSender3.getClass();
            zgVar3.P(new q57(intentSender3, null, 0, 0), n());
            return;
        }
        if (getIntent().hasExtra("launch_external_link_flow_pending_intent")) {
            PendingIntent pendingIntent4 = (PendingIntent) getIntent().getParcelableExtra("launch_external_link_flow_pending_intent");
            this.W = (ResultReceiver) getIntent().getParcelableExtra("launch_external_link_result_receiver");
            zg zgVar4 = this.Q;
            pendingIntent4.getClass();
            IntentSender intentSender4 = pendingIntent4.getIntentSender();
            intentSender4.getClass();
            zgVar4.P(new q57(intentSender4, null, 0, 0), n());
            return;
        }
        if (getIntent().hasExtra("billing_program_information_dialog_pending_intent")) {
            PendingIntent pendingIntent5 = (PendingIntent) getIntent().getParcelableExtra("billing_program_information_dialog_pending_intent");
            this.X = (ResultReceiver) getIntent().getParcelableExtra("billing_program_information_dialog_result_receiver");
            zg zgVar5 = this.R;
            pendingIntent5.getClass();
            IntentSender intentSender5 = pendingIntent5.getIntentSender();
            intentSender5.getClass();
            zgVar5.P(new q57(intentSender5, null, 0, 0), n());
            return;
        }
        if (getIntent().hasExtra("SUBSCRIPTION_MANAGEMENT_INTENT")) {
            PendingIntent pendingIntent6 = (PendingIntent) getIntent().getParcelableExtra("SUBSCRIPTION_MANAGEMENT_INTENT");
            this.Y = (ResultReceiver) getIntent().getParcelableExtra("subscription_management_action_result_receiver");
            zg zgVar6 = this.S;
            pendingIntent6.getClass();
            IntentSender intentSender6 = pendingIntent6.getIntentSender();
            intentSender6.getClass();
            zgVar6.P(new q57(intentSender6, null, 0, 0), n());
        }
    }

    @Override // defpackage.pw2, defpackage.ow2, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.T;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.U;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
        ResultReceiver resultReceiver3 = this.V;
        if (resultReceiver3 != null) {
            bundle.putParcelable("external_offer_flow_result_receiver", resultReceiver3);
        }
        ResultReceiver resultReceiver4 = this.W;
        if (resultReceiver4 != null) {
            bundle.putParcelable("launch_external_link_result_receiver", resultReceiver4);
        }
        ResultReceiver resultReceiver5 = this.X;
        if (resultReceiver5 != null) {
            bundle.putParcelable("billing_program_information_dialog_result_receiver", resultReceiver5);
        }
        ResultReceiver resultReceiver6 = this.Y;
        if (resultReceiver6 != null) {
            bundle.putParcelable("subscription_management_action_result_receiver", resultReceiver6);
        }
    }
}
