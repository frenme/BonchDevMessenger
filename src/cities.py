import pandas


def load_cities(path):
    frame = pandas.read_csv(path)
    frame["density"] = frame["population"] / frame["area_km2"]
    return frame
