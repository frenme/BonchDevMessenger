import pandas
from sklearn.cluster import KMeans


def load_cities(path):
    frame = pandas.read_csv(path)
    frame["density"] = frame["population"] / frame["area_km2"]
    return frame


def cluster_cities(frame, k, seed):
    columns = ["population", "area_km2", "metro", "coast"]
    model = KMeans(n_clusters=k, random_state=seed, n_init=10)
    return model.fit_predict(frame[columns].values)
