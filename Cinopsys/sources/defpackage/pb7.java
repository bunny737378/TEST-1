package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final class pb7 extends wa7 implements Map<String, wa7>, zc7 {
    public static final ob7 Companion = new ob7();
    public final Map q;

    public pb7(Map map) {
        map.getClass();
        this.q = map;
    }

    @Override // defpackage.wa7
    public final void b(StringBuilder sb) {
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : this.q.entrySet()) {
            String str = (String) entry.getKey();
            wa7 wa7Var = (wa7) entry.getValue();
            if (!z) {
                sb.append(',');
            }
            ncg.a(str, sb);
            sb.append(':');
            wa7Var.b(sb);
            z = false;
        }
        sb.append('}');
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ wa7 compute(String str, BiFunction<? super String, ? super wa7, ? extends wa7> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ wa7 computeIfAbsent(String str, Function<? super String, ? extends wa7> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ wa7 computeIfPresent(String str, BiFunction<? super String, ? super wa7, ? extends wa7> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return this.q.containsKey((String) obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (!(obj instanceof wa7)) {
            return false;
        }
        return this.q.containsValue((wa7) obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, wa7>> entrySet() {
        return this.q.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return e77.i(this.q, obj);
    }

    @Override // java.util.Map
    public final wa7 get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return (wa7) this.q.get((String) obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.q.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.q.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.q.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ wa7 merge(String str, wa7 wa7Var, BiFunction<? super wa7, ? super wa7, ? extends wa7> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ wa7 put(String str, wa7 wa7Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends wa7> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ wa7 putIfAbsent(String str, wa7 wa7Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final wa7 remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ wa7 replace(String str, wa7 wa7Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction<? super String, ? super wa7, ? extends wa7> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.q.size();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(this.q.size() * 6);
        b(sb);
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection<wa7> values() {
        return this.q.values();
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(String str, wa7 wa7Var, wa7 wa7Var2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
