import pandas
from sklearn.cluster import KMeans
from sklearn.metrics import silhouette_score


def load_cities(path):
    frame = pandas.read_csv(path)
    frame["density"] = frame["population"] / frame["area_km2"]
    return frame


def cluster_cities(frame, k, seed):
    columns = ["population", "area_km2", "metro", "coast"]
    model = KMeans(n_clusters=k, random_state=seed, n_init=10)
    return model.fit_predict(frame[columns].values)


def cluster_sizes(frame, k, seed):
    labels = cluster_cities(frame, k, seed)
    counts = {}
    for label in labels:
        key = int(label)
        counts[key] = counts.get(key, 0) + 1
    return counts


def silhouette(frame, k, seed):
    labels = cluster_cities(frame, k, seed)
    columns = ["population", "area_km2", "metro", "coast"]
    return float(silhouette_score(frame[columns].values, labels))


def inertia_curve(frame, ks, seed):
    columns = ["population", "area_km2", "metro", "coast"]
    values = []
    for k in ks:
        model = KMeans(n_clusters=k, random_state=seed, n_init=10)
        model.fit(frame[columns].values)
        values.append(float(model.inertia_))
    return values


def biggest_city(frame, k, seed):
    work = frame.copy()
    work["label"] = cluster_cities(frame, k, seed)
    best = {}
    for label, group in work.groupby("label"):
        row = group.sort_values("population", ascending=False).iloc[0]
        best[int(label)] = row["name"]
    return best


def coast_share(frame, k, seed):
    work = frame.copy()
    work["label"] = cluster_cities(frame, k, seed)
    return {int(label): float(group["coast"].mean()) for label, group in work.groupby("label")}
