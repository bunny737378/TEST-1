package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class axk extends jyk {
    public final /* synthetic */ byte w = 2;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public axk(eb2 eb2Var, Bundle bundle, xwk xwkVar) {
        super((uyk) eb2Var.t, true);
        this.y = bundle;
        this.z = xwkVar;
        this.x = eb2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.jyk
    public final void a() {
        Boolean boolValueOf;
        Bundle bundle = null;
        jvk jvkVarAsInterface = null;
        switch (this.w) {
            case 0:
                jvk jvkVar = ((uyk) this.x).f;
                ual.p(jvkVar);
                jvkVar.setUserProperty(null, (String) this.y, new uka((String) this.z), false, this.q);
                break;
            case 1:
                try {
                    Context context = (Context) this.y;
                    ual.p(context);
                    String strN0 = ick.N0(context);
                    Resources resources = context.getResources();
                    if (TextUtils.isEmpty(strN0)) {
                        strN0 = ick.N0(context);
                    }
                    int identifier = resources.getIdentifier("google_analytics_force_disable_updates", "bool", strN0);
                    if (identifier != 0) {
                        try {
                            boolValueOf = Boolean.valueOf(resources.getBoolean(identifier));
                        } catch (Resources.NotFoundException unused) {
                            boolValueOf = null;
                        }
                    } else {
                        boolValueOf = null;
                    }
                    uyk uykVar = (uyk) this.x;
                    try {
                        jvkVarAsInterface = ivk.asInterface(hl4.c(context, (boolValueOf == null || !boolValueOf.booleanValue()) != false ? hl4.c : hl4.b, ModuleDescriptor.MODULE_ID).b("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
                    } catch (dl4 | ExceptionInInitializerError | NoClassDefFoundError e) {
                        uykVar.d(e, true, false);
                    }
                    uykVar.f = jvkVarAsInterface;
                    if (uykVar.f != null) {
                        int iA = hl4.a(context, ModuleDescriptor.MODULE_ID);
                        int iD = hl4.d(context, ModuleDescriptor.MODULE_ID, false);
                        int iMax = Math.max(iA, iD);
                        boolean z = Boolean.TRUE.equals(boolValueOf) || iD < iA;
                        long j = iMax;
                        uykVar.g = j;
                        vwk vwkVar = new vwk(192000L, j, z, (Bundle) this.z, ick.N0(context));
                        long j2 = uykVar.g;
                        jvk jvkVar2 = uykVar.f;
                        if (j2 < 169) {
                            ual.p(jvkVar2);
                            jvkVar2.initialize(new uka(context), vwkVar, this.q);
                        } else {
                            ual.p(jvkVar2);
                            jvkVar2.initializeWithElapsedTime(new uka(context), vwkVar, this.q, this.t);
                        }
                    } else {
                        Log.w("FA", "Failed to connect to measurement client.");
                    }
                } catch (Exception e2) {
                    ((uyk) this.x).d(e2, true, false);
                    return;
                }
                break;
            default:
                Bundle bundle2 = (Bundle) this.y;
                if (bundle2 != null) {
                    bundle = new Bundle();
                    if (bundle2.containsKey("com.google.app_measurement.screen_service")) {
                        Object obj = bundle2.get("com.google.app_measurement.screen_service");
                        if (obj instanceof Bundle) {
                            bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                        }
                    }
                }
                jvk jvkVar3 = ((uyk) ((eb2) this.x).t).f;
                ual.p(jvkVar3);
                jvkVar3.onActivityCreatedByScionActivityInfo((xwk) this.z, bundle, this.t);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public axk(uyk uykVar, Context context, Bundle bundle) {
        super(uykVar, true);
        this.y = context;
        this.z = bundle;
        this.x = uykVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public axk(uyk uykVar, String str, String str2) {
        super(uykVar, true);
        this.y = str;
        this.z = str2;
        Objects.requireNonNull(uykVar);
        this.x = uykVar;
    }
}
