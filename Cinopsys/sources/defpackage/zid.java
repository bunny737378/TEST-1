package defpackage;

import android.graphics.Color;
import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class zid {
    public static final cvg a = new cvg(new vid(22));

    public static final RenderEffect a(RuntimeShader runtimeShader, String[] strArr, RenderEffect[] renderEffectArr) {
        String str;
        Object next = null;
        if (strArr.length == 0) {
            ds.i("shaderNames must contain at least one shader uniform name");
            return null;
        }
        if (strArr.length < renderEffectArr.length) {
            ds.g(cg5.j(strArr.length, renderEffectArr.length, "shaderNames (", ") must be >= inputs (", ")"));
            return null;
        }
        int length = renderEffectArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (renderEffectArr[i] == null) {
                break;
            }
            i++;
        }
        if (i < 0 || (str = (String) ze0.R0(i, strArr)) == null) {
            str = (String) ze0.N0(strArr);
        }
        try {
            Iterator it = ((ArrayList) ze0.M0(renderEffectArr)).iterator();
            if (it.hasNext()) {
                next = it.next();
                while (it.hasNext()) {
                    next = RenderEffect.createChainEffect(vbd.e(it.next()), vbd.e(next));
                    next.getClass();
                }
            }
            RenderEffect renderEffectE = vbd.e(next);
            RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShader, str);
            if (renderEffectE == null) {
                renderEffectCreateRuntimeShaderEffect.getClass();
                return renderEffectCreateRuntimeShaderEffect;
            }
            renderEffectCreateRuntimeShaderEffect.getClass();
            RenderEffect renderEffectCreateChainEffect = RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, renderEffectE);
            renderEffectCreateChainEffect.getClass();
            return renderEffectCreateChainEffect;
        } catch (xid e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new xid("Unable to construct a runtime shader render effect", e2);
        }
    }

    public static final vv b(sjb sjbVar, String[] strArr, RenderEffect[] renderEffectArr) {
        sjbVar.getClass();
        try {
            return new vv(sjbVar, strArr, renderEffectArr);
        } catch (xid e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new xid("Unable to construct a runtime shader render effect", e2);
        }
    }

    public static final RenderEffect c(sjb sjbVar, String[] strArr, RenderEffect[] renderEffectArr, gt5 gt5Var) {
        sjbVar.getClass();
        w0d w0dVar = new w0d();
        gt5Var.j(w0dVar);
        try {
            return sjbVar.a().a(w0dVar, strArr, renderEffectArr);
        } catch (xid e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new xid("Unable to construct a runtime shader render effect", e2);
        }
    }

    public static final long d(long j) {
        if (j == 16) {
            return 0L;
        }
        return ((int) (63 & j)) <= 15 ? j : Color.pack(wl2.h(j), wl2.g(j), wl2.e(j), wl2.d(j), p37.a(wl2.f(j)));
    }
}
