package defpackage;

import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.LocaleList;
import android.text.TextUtils;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class bkb implements tjb {
    public final yb3 a;
    public final Context b;
    public final w6e c;
    public final pd8 d;
    public TextClassifier f;
    public final v4a e = new v4a();
    public final f4b g = tl8.B(null);
    public final Object h = new Object();

    public bkb(yb3 yb3Var, Context context, w6e w6eVar, pd8 pd8Var) {
        this.a = yb3Var;
        this.b = context;
        this.c = w6eVar;
        this.d = pd8Var;
    }

    public final void a(nzg nzgVar, CharSequence charSequence, long j, gt5 gt5Var) {
        v4a v4aVar = this.e;
        izg izgVar = null;
        if (v4aVar.f()) {
            izg izgVar2 = (izg) this.g.getValue();
            if (izgVar2 == null || !h5h.c(j, izgVar2.b) || !e77.i(charSequence, izgVar2.a)) {
                izgVar2 = null;
            }
            v4aVar.g(null);
            izgVar = izgVar2;
        }
        if (izgVar == null) {
            gt5Var.j(nzgVar);
            return;
        }
        ArrayList arrayList = izgVar.d;
        TextClassification textClassification = izgVar.c;
        boolean zIsEmpty = textClassification.getActions().isEmpty();
        Object obj = this.h;
        if (!zIsEmpty) {
            nzgVar.a.b(new g0h(obj, textClassification, 0, (Drawable) arrayList.get(0)));
        } else if ((textClassification.getIcon() != null || !TextUtils.isEmpty(textClassification.getLabel())) && (textClassification.getIntent() != null || textClassification.getOnClickListener() != null)) {
            nzgVar.a.b(new g0h(obj, textClassification, -1, textClassification.getIcon()));
        }
        gt5Var.j(nzgVar);
        List<RemoteAction> actions = textClassification.getActions();
        int size = actions.size();
        for (int i = 0; i < size; i++) {
            vm4.e(actions.get(i));
            if (i > 0) {
                nzgVar.a.b(new g0h(obj, textClassification, i, (Drawable) arrayList.get(i)));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.CharSequence, java.lang.Object, v4a] */
    public final Object b(CharSequence charSequence, long j, TextClassifier textClassifier, la3 la3Var) {
        vjb vjbVar;
        long j2;
        CharSequence charSequence2;
        TextClassifier textClassifier2;
        v4a v4aVar;
        Object obj;
        ?? r1;
        izg izgVarC;
        if (la3Var instanceof vjb) {
            vjbVar = (vjb) la3Var;
            int i = vjbVar.D;
            if ((i & Integer.MIN_VALUE) != 0) {
                vjbVar.D = i - Integer.MIN_VALUE;
            } else {
                vjbVar = new vjb(this, la3Var);
            }
        } else {
            vjbVar = new vjb(this, la3Var);
        }
        Object obj2 = vjbVar.B;
        int i2 = vjbVar.D;
        f4b f4bVar = this.g;
        woi woiVar = woi.a;
        v4a v4aVar2 = this.e;
        jc3 jc3Var = jc3.q;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        j2 = vjbVar.A;
                        v4a v4aVar3 = vjbVar.x;
                        textClassifier2 = (TextClassifier) vjbVar.w;
                        charSequence2 = vjbVar.v;
                        d26.N(obj2);
                        v4aVar = v4aVar3;
                    } else {
                        if (i2 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        v4aVar2 = vjbVar.z;
                        izgVarC = vjbVar.y;
                        d26.N(obj2);
                    }
                    f4bVar.setValue(izgVarC);
                    return woiVar;
                }
                d26.N(obj2);
                vjbVar.v = charSequence;
                vjbVar.w = textClassifier;
                vjbVar.x = v4aVar2;
                j2 = j;
                vjbVar.A = j2;
                vjbVar.D = 1;
                if (v4aVar2.c(vjbVar) == jc3Var) {
                    return jc3Var;
                }
                charSequence2 = charSequence;
                textClassifier2 = textClassifier;
                v4aVar = v4aVar2;
                f4bVar.setValue(izgVarC);
                return woiVar;
            } finally {
                v4aVar2.g(null);
            }
            izg izgVar = (izg) f4bVar.getValue();
            if (izgVar != null) {
                try {
                    if (h5h.c(j2, izgVar.b) && e77.i(charSequence2, izgVar.a)) {
                        v4aVar.g(null);
                        return woiVar;
                    }
                    r1 = 0;
                } catch (Throwable th) {
                    th = th;
                    obj = null;
                    v4aVar.g(obj);
                    throw th;
                }
            } else {
                r1 = 0;
            }
            v4aVar.g(r1);
            izgVarC = c(charSequence2, j2, textClassifier2.classifyText(new TextClassification.Request.Builder(charSequence2, h5h.g(j2), h5h.f(j2)).setDefaultLocales(d()).build()));
            vjbVar.v = r1;
            vjbVar.w = r1;
            vjbVar.x = r1;
            vjbVar.y = izgVarC;
            vjbVar.z = v4aVar2;
            vjbVar.A = j2;
            vjbVar.D = 2;
            if (v4aVar2.c(vjbVar) == jc3Var) {
                return jc3Var;
            }
        } catch (Throwable th2) {
            th = th2;
            obj = null;
        }
    }

    public final izg c(CharSequence charSequence, long j, TextClassification textClassification) {
        Icon icon;
        int size = textClassification.getActions().size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            RemoteAction remoteAction = textClassification.getActions().get(i);
            RemoteAction remoteActionE = vm4.e(remoteAction);
            Drawable drawableLoadDrawable = null;
            if (i != 0 && !remoteActionE.shouldShowIcon()) {
                remoteAction = null;
            }
            RemoteAction remoteActionE2 = vm4.e(remoteAction);
            if (remoteActionE2 != null && (icon = remoteActionE2.getIcon()) != null) {
                drawableLoadDrawable = icon.loadDrawable(this.b);
            }
            arrayList.add(drawableLoadDrawable);
        }
        return new izg(charSequence, j, textClassification, arrayList);
    }

    public final LocaleList d() {
        pd8 pd8Var = this.d;
        ArrayList arrayList = new ArrayList(rl2.t0(pd8Var, 10));
        Iterator it = pd8Var.q.iterator();
        while (it.hasNext()) {
            arrayList.add(((kd8) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(CharSequence charSequence, long j, la3 la3Var) {
        wjb wjbVar;
        if (la3Var instanceof wjb) {
            wjbVar = (wjb) la3Var;
            int i = wjbVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                wjbVar.x = i - Integer.MIN_VALUE;
            } else {
                wjbVar = new wjb(this, la3Var);
            }
        } else {
            wjbVar = new wjb(this, la3Var);
        }
        Object obj = wjbVar.v;
        int i2 = wjbVar.x;
        woi woiVar = woi.a;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        if (charSequence.length() != 0 && !h5h.d(j)) {
            xjb xjbVar = new xjb(j, null, this, charSequence);
            wjbVar.x = 1;
            Object objT = i53.T(this.a, new zjb(this, xjbVar, null), wjbVar);
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }
}
